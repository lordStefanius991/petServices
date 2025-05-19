package it.nesea.nservices.joboffer.service.impl;

import it.nesea.nservices.common.dto.BaseResponse;
import it.nesea.nservices.common.dto.HeaderParams;
import it.nesea.nservices.common.dto.ClienteDto;
import it.nesea.nservices.common.exception.NservicesException;
import it.nesea.nservices.common.utils.RestUtils;
import it.nesea.nservices.joboffer.dto.*;
import it.nesea.nservices.joboffer.entity.*;
import it.nesea.nservices.joboffer.mapper.*;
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
    private final TipologiaFiguraProfessionaleMapper tipologiaFiguraProfessionaleMapper;
    private final PrioritaMapper prioritaMapper;
    private final StatoMapper statoMapper;


    @Value("${gestione.commesse.clienti.cercaPerId}")
    private String gestioneCommesseUrl;

    @Value("${gestione.commesse.clienti.cercaPerIdIn}")
    private String gestioneCommesseListaInteriUrl;

    @Override
    @Transactional
    public JobDto createJob(JobDto jobDto, HeaderParams headerParams) throws NservicesException {
        log.info("Creazione di una nuova job offer per cliente con ID [{}] per utente [{}]", jobDto.getIdCliente(), headerParams.getUsername());

        // Trova Priorita e Stato
        Priorita priorita = prioritaRepository.findByNome(jobDto.getPriorita())
                .orElseThrow(() -> new NservicesException("Priorità non trovata: " + jobDto.getPriorita(), 404));
        Stato stato = statoRepository.findByNome(jobDto.getStato())
                .orElseThrow(() -> new NservicesException("Stato non trovato: " + jobDto.getStato(), 404));

        // Converte il DTO in entità
        Job job = jobMapper.toEntity(jobDto);
        job.setPriorita(priorita);
        job.setStato(stato);

        // Salva le entità FiguraProfessionale prima di salvare la Job
        if (job.getFigureProfessionali() != null && !job.getFigureProfessionali().isEmpty()) {
            for (FiguraProfessionale figura : job.getFigureProfessionali()) {
                // Valida e imposta la TipologiaFiguraProfessionale
                Short idTipologia = figuraProfessionaleMapper.toDto(figura).getIdTipologia();
                if (idTipologia != null) {
                    TipologiaFiguraProfessionale tipologia = tipologiaFiguraProfessionaleRepository.findById(idTipologia)
                            .orElseThrow(() -> new NservicesException("Tipologia figura professionale non trovata con ID: " + idTipologia, 404));
                    figura.setTipologia(tipologia);
                } else {
                    throw new NservicesException("idTipologia non può essere nullo per la figura professionale", 400);
                }
                figuraProfessionaleRepository.save(figura);
            }
        }

        // Salva il Job
        Job savedJob = jobRepository.save(job);
        log.info("Job offer salvata con ID: {}", savedJob.getId());

        // Converti in DTO per la risposta
        JobDto savedJobDto = jobMapper.toDto(savedJob);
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
        Set<FiguraProfessionale> updatedFigure = new HashSet<>();

        // Converti i DTO in entità e aggiorna o crea
        for (FiguraProfessionaleDto figuraDto : jobDto.getFigureProfessionali()) {
            FiguraProfessionale figura;
            if (figuraDto.getId() != null) {
                // Cerca una figura esistente con quell'ID
                figura = figuraProfessionaleRepository.findById(figuraDto.getId())
                        .orElseGet(() -> {
                            log.warn("Figura con ID {} non trovata, creazione di una nuova figura", figuraDto.getId());
                            return figuraProfessionaleMapper.toEntity(figuraDto);
                        });
                if (figura.getId() != null) {
                    // Aggiorna la figura esistente
                    figuraProfessionaleMapper.updateFiguraProfessionaleFromDto(figuraDto, figura);
                }
            } else {
                // Nessun ID, crea una nuova figura
                figura = figuraProfessionaleMapper.toEntity(figuraDto);
            }

            // Valida e imposta la TipologiaFiguraProfessionale
            if (figuraDto.getIdTipologia() != null) {
                TipologiaFiguraProfessionale tipologia = tipologiaFiguraProfessionaleRepository.findById(figuraDto.getIdTipologia())
                        .orElseThrow(() -> new NservicesException("Tipologia figura professionale non trovata con ID: " + figuraDto.getIdTipologia(), 404));
                figura.setTipologia(tipologia);
            } else {
                throw new NservicesException("idTipologia non può essere nullo per la figura professionale", 400);
            }

            // Salva la figura per garantire un ID valido
            figura = figuraProfessionaleRepository.save(figura);

            // Sincronizza la relazione bidirezionale
            figura.getJobs().add(job);
            updatedFigure.add(figura);
        }

        // Sostituisci completamente la collezione figureProfessionali
        job.getFigureProfessionali().clear(); // Rimuove tutte le associazioni esistenti
        job.getFigureProfessionali().addAll(updatedFigure); // Aggiunge le nuove associazioni

        // Forza l'inserimento nella tabella job_figura_professionale per le nuove figure
        for (FiguraProfessionale figura : updatedFigure) {
            if (!jobRepository.existsJobFiguraProfessionale(job.getId(), figura.getId())) {
                jobRepository.insertJobFiguraProfessionale(job.getId(), figura.getId());
            }
        }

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

        /* Popola il campo cliente  (lascio temporaneamente)
        ClienteDto clienteDto = findClientInfo(headerParams, String.valueOf(job.getIdCliente()));
        if (clienteDto != null && clienteDto.getNome() != null) {
            jobDto.setCliente(clienteDto.getNome());
        } else {
            log.warn("Impossibile popolare il campo 'cliente': nome non trovato per clientId [{}]", job.getIdCliente());
        }*/

        return jobDto;
    }


    @Override
    @Transactional(readOnly = true)
    public List<JobDto> searchJobsByFilters(Short prioritaId, Short idTipologia,
                                            List<CompetenzaDto> competenze,
                                            HeaderParams headerParams) throws NservicesException {
        log.info("Ricerca job con filtri: prioritaId [{}], idTipologia [{}], competenze [{}], utente [{}]",
                prioritaId, idTipologia, competenze, headerParams.getUsername());

        // Validazione parametri
        if (prioritaId != null) {
            prioritaRepository.findById(prioritaId)
                    .orElseThrow(() -> new NservicesException("Priorità non trovata con ID: " + prioritaId, 404));
        }
        if (idTipologia != null) {
            tipologiaFiguraProfessionaleRepository.findById(idTipologia)
                    .orElseThrow(() -> new NservicesException("Tipologia figura professionale non trovata con ID: " + idTipologia, 404));
        }

        // Costruzione della Specification
        var spec = it.nesea.nservices.joboffer.repository.JobSpecifications.searchJobs(prioritaId, idTipologia, competenze);
        List<Job> jobs = jobRepository.findAll(spec);

        if (jobs.isEmpty()) {
            log.info("Nessuna job trovata con i filtri specificati");
            return List.of();
        }

        List<JobDto> jobDtos = jobMapper.toDtoList(jobs);
        log.info("Trovate {} job con i filtri specificati", jobDtos.size());
        return jobDtos;
    }


    @Override
    @Transactional(readOnly = true)
    public List<TipologiaFiguraProfessionaleDto> findAllTipologiaFiguraProfessionale(HeaderParams headerParams) throws NservicesException {
        log.info("Recupero tutte le tipologie di figura professionale per utente [{}]", headerParams.getUsername());
        List<TipologiaFiguraProfessionale> tipologie = tipologiaFiguraProfessionaleRepository.findAll();
        List<TipologiaFiguraProfessionaleDto> dtos = tipologiaFiguraProfessionaleMapper.toDtoList(tipologie);
        log.info("Recuperate {} tipologie di figura professionale", dtos.size());
        return dtos;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrioritaDto> findAllPriorita(HeaderParams headerParams) throws NservicesException {
        log.info("Recupero tutte le priorità per utente [{}]", headerParams.getUsername());
        List<Priorita> priorita = prioritaRepository.findAll();
        List<PrioritaDto> dtos = prioritaMapper.toDtoList(priorita);
        log.info("Recuperate {} priorità", dtos.size());
        return dtos;
    }

    @Override
    @Transactional(readOnly = true)
    public List<StatoDto> findAllStato(HeaderParams headerParams) throws NservicesException {
        log.info("Recupero tutti gli stati per utente [{}]", headerParams.getUsername());
        List<Stato> stati = statoRepository.findAll();
        List<StatoDto> dtos = statoMapper.toDtoList(stati);
        log.info("Recuperati {} stati", dtos.size());
        return dtos;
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