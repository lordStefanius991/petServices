package it.nesea.nservices.joboffer.service.impl;

import it.nesea.nservices.common.dto.BaseResponse;
import it.nesea.nservices.common.dto.HeaderParams;
import it.nesea.nservices.common.dto.ClienteDto;
import it.nesea.nservices.common.exception.NservicesException;
import it.nesea.nservices.common.utils.RestUtils;
import it.nesea.nservices.joboffer.dto.FiguraProfessionaleDto;
import it.nesea.nservices.joboffer.dto.JobDto;
import it.nesea.nservices.joboffer.entity.Job;
import it.nesea.nservices.joboffer.entity.Priorita;
import it.nesea.nservices.joboffer.entity.Stato;
import it.nesea.nservices.joboffer.entity.FiguraProfessionale;
import it.nesea.nservices.joboffer.mapper.FiguraProfessionaleMapper;
import it.nesea.nservices.joboffer.mapper.JobMapper;
import it.nesea.nservices.joboffer.repository.*;
import it.nesea.nservices.joboffer.service.JobService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final PrioritaRepository prioritaRepository;
    private final StatoRepository statoRepository;
    private final JobMapper jobMapper;
    private final FiguraProfessionaleRepository figuraProfessionaleRepository;
    private final TipologiaFiguraProfessionaleRepository tipologiaFiguraProfessionaleRepository;
    private final FiguraProfessionaleMapper figuraProfessionaleMapper;

    @Value("${gestione.commesse.clienti.cercaPerId}")
    private String gestioneCommesseUrl;

    @Value("${gestione.commesse.clienti.cercaPerIdIn}")
    private String gestioneCommesseListaInteriUrl;

    @Override
    @Transactional
    public JobDto createJob(JobDto jobDto, HeaderParams headerParams) throws NservicesException {
        log.info("Creazione di una nuova job offer per cliente con ID [{}] per utente [{}]", jobDto.getIdCliente(), headerParams.getUsername());

        // Commentata la chiamata a findClientInfo
        // ClienteDto clienteDto = findClientInfo(headerParams, String.valueOf(jobDto.getIdCliente()));
        // if (clienteDto == null) {
        //     throw new NservicesException("Cliente non trovato", 404);
        // }

        Priorita priorita = prioritaRepository.findByNome(jobDto.getPriorita())
                .orElseThrow(() -> new NservicesException("Priorità non trovata: " + jobDto.getPriorita(), 404));
        Stato stato = statoRepository.findByNome(jobDto.getStato())
                .orElseThrow(() -> new NservicesException("Stato non trovato: " + jobDto.getStato(), 404));

        Job job = jobMapper.toEntity(jobDto);
        job.setPriorita(priorita);
        job.setStato(stato);

        // Salva le entità FiguraProfessionale prima di salvare la Job
        if (job.getFigureProfessionali() != null && !job.getFigureProfessionali().isEmpty()) {
            for (FiguraProfessionale figura : job.getFigureProfessionali()) {
                figuraProfessionaleRepository.save(figura);
            }
        }

        Job savedJob = jobRepository.save(job);
        log.info("Job offer salvata con ID: {}", savedJob.getId());

        JobDto savedJobDto = jobMapper.toDto(savedJob);
        // savedJobDto.setCliente(clienteDto.getNome());
        return savedJobDto;
    }

    @Override
    @Transactional
    public JobDto updateJob(Integer id, JobDto jobDto, HeaderParams headerParams) throws NservicesException {
        log.info("Aggiornamento job offer con ID [{}] per utente [{}]", id, headerParams.getUsername());

        // Trova la job offer esistente
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new NservicesException("Job offer non trovata", 404));

        // Trova Priorita e Stato
        Priorita priorita = prioritaRepository.findByNome(jobDto.getPriorita())
                .orElseThrow(() -> new NservicesException("Priorità non trovata: " + jobDto.getPriorita(), 404));
        Stato stato = statoRepository.findByNome(jobDto.getStato())
                .orElseThrow(() -> new NservicesException("Stato non trovato: " + jobDto.getStato(), 404));

        // Aggiorna i campi del Job
        jobMapper.updateJobFromDto(jobDto, job);
        job.setPriorita(priorita);
        job.setStato(stato);

        // Gestione delle FigureProfessionali
        Set<FiguraProfessionale> existingFigure = job.getFigureProfessionali();
        Set<FiguraProfessionale> updatedFigure = new HashSet<>();

        // Converti i DTO in entità e aggiorna o crea
        for (FiguraProfessionaleDto figuraDto : jobDto.getFigureProfessionali()) {
            FiguraProfessionale figura;
            if (figuraDto.getId() != null) {
                // Cerca una figura esistente con quell'ID
                Optional<FiguraProfessionale> existing = existingFigure.stream()
                        .filter(f -> f.getId() != null && figuraDto.getId().equals(f.getId()))
                        .findFirst();
                if (existing.isPresent()) {
                    // Aggiorna la figura esistente
                    figura = existing.get();
                    figuraProfessionaleMapper.updateFiguraProfessionaleFromDto(figuraDto, figura);
                } else {
                    // ID fornito ma non trovato, crea una nuova figura
                    log.warn("Figura con ID {} non trovata, creazione di una nuova figura", figuraDto.getId());
                    figura = figuraProfessionaleMapper.toEntity(figuraDto);
                }
            } else {
                // Nessun ID, crea una nuova figura
                figura = figuraProfessionaleMapper.toEntity(figuraDto);
            }

            // Salva la figura per garantire un ID valido
            figura = figuraProfessionaleRepository.save(figura);
            updatedFigure.add(figura);
        }

        // Sostituisci la collezione esistente con quella aggiornata
        job.getFigureProfessionali().clear();
        job.getFigureProfessionali().addAll(updatedFigure);

        // Salva l'aggiornamento
        Job updatedJob = jobRepository.save(job);
        log.info("Job offer aggiornata con successo: {}", updatedJob.getId());

        // Converti in DTO per la risposta
        JobDto updatedJobDto = jobMapper.toDto(updatedJob);
        return updatedJobDto;
    }

    
    @Override
    @Transactional
    public void deleteJob(Integer id, HeaderParams headerParams) throws NservicesException {
        log.info("Eliminazione job offer con ID [{}] per utente [{}]", id, headerParams.getUsername());

        // Recupera il Job con le sue relazioni caricate
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new NservicesException("Job offer non trovata", 404));

        // Elimina il Job
        jobRepository.delete(job);

        log.info("Job offer con ID [{}] e tutte le figure professionali associate eliminate con successo", id);
    }

    @Override
    @Transactional(readOnly = true)
    public JobDto getJobById(Integer id, HeaderParams headerParams) throws NservicesException {
        log.info("Recupero job offer con ID [{}] per utente [{}]", id, headerParams.getUsername());

        // Trova la job offer esistente
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new NservicesException("Job offer non trovata", 404));

        // Converti Entity in DTO
        JobDto jobDto = jobMapper.toDto(job);

        // Popola il campo cliente
       // ClienteDto clienteDto = findClientInfo(headerParams, String.valueOf(job.getIdCliente()));
        //if (clienteDto != null && clienteDto.getNome() != null) {
       //     jobDto.setCliente(clienteDto.getNome());
       // } else {
      //      log.warn("Impossibile popolare il campo 'cliente': nome non trovato per clientId [{}]", job.getIdCliente());
       // }

        return jobDto;
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobDto> getAllJobsByClientId(Short clientId, HeaderParams headerParams) throws NservicesException {
        log.info("Recupero tutte le job offer per cliente con ID [{}]", clientId);

        // Cerca tutte le job offer per il clientId
        List<Job> jobs = jobRepository.findByIdCliente(clientId);
        if (jobs.isEmpty()) {
            log.info("Nessuna job offer trovata per il cliente con ID [{}]", clientId);
            return List.of();
        }

        // Converti la lista di entità in una lista di DTO
        List<JobDto> jobDtos = jobMapper.toDtoList(jobs);

        // Popola il campo cliente
       // ClienteDto clienteDto = findClientInfo(headerParams, String.valueOf(clientId));
       // jobDtos.forEach(dto -> {
       //     if (clienteDto != null && clienteDto.getNome() != null) {
       //         dto.setCliente(clienteDto.getNome());
        //    } else {
        //        log.warn("Impossibile popolare il campo 'cliente': nome non trovato per clientId [{}]", clientId);
        //    }
       // });

        return jobDtos;
    }
    @Override
    @Transactional(readOnly = true)
    public List<JobDto> getAllJobsByPriorita(Short prioritaId, HeaderParams headerParams) throws NservicesException {
        log.info("Recupero tutte le job offer con priorità ID [{}] per utente [{}]", prioritaId, headerParams.getUsername());

        prioritaRepository.findById(prioritaId)
                .orElseThrow(() -> new NservicesException("Priorità non trovata con ID: " + prioritaId, 404));

        List<Job> jobs = jobRepository.findByPrioritaId(prioritaId);
        if (jobs.isEmpty()) {
            log.info("Nessuna job offer trovata con priorità ID [{}]", prioritaId);
            return List.of();
        }

        List<JobDto> jobDtos = jobMapper.toDtoList(jobs);
        return jobDtos;
    }


    @Override
    @Transactional(readOnly = true)
    public List<JobDto> getAllJobsByTipologiaFiguraProfessionale(Short idTipologia, HeaderParams headerParams) throws NservicesException {
        log.info("Recupero tutte le job offer con tipologia figura professionale ID [{}] per utente [{}]", idTipologia, headerParams.getUsername());

        // Verifica che l'id_tipologia esista
        tipologiaFiguraProfessionaleRepository.findById(idTipologia)
                .orElseThrow(() -> new NservicesException("Tipologia figura professionale non trovata con ID: " + idTipologia, 404));

        // Recupera le job associate
        List<Job> jobs = jobRepository.findByTipologiaFiguraProfessionaleId(idTipologia);
        if (jobs.isEmpty()) {
            log.info("Nessuna job offer trovata con tipologia figura professionale ID [{}]", idTipologia);
            return List.of();
        }

        // Converti in DTO
        List<JobDto> jobDtos = jobMapper.toDtoList(jobs);
        return jobDtos;
    }


    private ClienteDto findClientInfo(HeaderParams headerParams, String clientId) throws NservicesException {
        if (clientId == null) {
            log.warn("clientId è null, impossibile recuperare informazioni sul cliente");
            return null;
        }
        try {
            String url = gestioneCommesseUrl + "/" + clientId;
            log.debug("Chiamata al backend dei clienti con URL: {}", url);
            BaseResponse<ClienteDto> response = RestUtils.callApiWithExchangeForBaseResponse(headerParams, url, HttpMethod.GET, ClienteDto.class);

            if (response == null || response.getData() == null) {
                log.warn("Risposta del servizio gestione-commesse non contiene dati per clientId [{}]", clientId);
                return null;
            }

            ClienteDto clienteDto = new ClienteDto();
            Object data = response.getData();

            //stessa procedura per recuperare il cliente
            if (data instanceof LinkedHashMap) {
                LinkedHashMap<String, Object> dataMap = (LinkedHashMap<String, Object>) data;
                clienteDto.setNome(dataMap.get("nome") != null ? dataMap.get("nome").toString() : null);
                clienteDto.setEmail(dataMap.get("email") != null ? dataMap.get("email").toString() : null);
                clienteDto.setDescrizione(dataMap.get("descrizione") != null ? dataMap.get("descrizione").toString() : null);
            } else if (data instanceof ClienteDto) {
                ClienteDto dataDto = (ClienteDto) data;
                clienteDto.setNome(dataDto.getNome());
                clienteDto.setEmail(dataDto.getEmail());
                clienteDto.setDescrizione(dataDto.getDescrizione());
            } else {
                log.error("Tipo di dato inatteso restituito dal servizio gestione-commesse per clientId [{}]: {}", clientId, data.getClass().getName());
                throw new NservicesException("Tipo di dato inatteso restituito dal servizio gestione-commesse", 500);
            }
            return clienteDto;

        } catch (HttpClientErrorException.Forbidden e) {
            log.error("Accesso negato al servizio gestione-commesse per clientId [{}]: {}", clientId, e.getMessage());
            throw new NservicesException("Accesso negato al servizio gestione-commesse", 403);
        } catch (HttpClientErrorException.NotFound e) {
            log.error("Cliente non trovato per clientId [{}]: {}", clientId, e.getMessage());
            throw new NservicesException("Cliente non trovato", 404);
        } catch (Exception e) {
            log.error("Errore durante la chiamata a gestione-commesse per clientId [{}]: {}", clientId, e.getMessage());
            throw new NservicesException("Errore durante il recupero del cliente", 500);
        }
    }
}