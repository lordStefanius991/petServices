package it.nesea.nservices.joboffer.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import it.nesea.nservices.common.cache.GestioneUtentiCache;
import it.nesea.nservices.common.dto.*;
import it.nesea.nservices.common.exception.NservicesException;
import it.nesea.nservices.common.utils.RestUtils;
import it.nesea.nservices.joboffer.dto.CompetenzaDto;
import it.nesea.nservices.joboffer.dto.FiguraProfessionaleDto;
import it.nesea.nservices.joboffer.dto.JobDto;
import it.nesea.nservices.joboffer.dto.RisorsaPresentataDto;
import it.nesea.nservices.joboffer.entity.FiguraProfessionale;
import it.nesea.nservices.joboffer.entity.Job;
import it.nesea.nservices.joboffer.entity.RisorsaPresentata;
import it.nesea.nservices.joboffer.mapper.RisorsaPresentataMapper;
import it.nesea.nservices.joboffer.repository.JobRepository;
import it.nesea.nservices.joboffer.repository.RisorsaPresentataRepository;
import it.nesea.nservices.joboffer.service.RisorsaPresentataService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class RisorsaPresentataServiceImpl implements RisorsaPresentataService {

    private final RisorsaPresentataRepository risorsaPresentataRepository;
    private final RisorsaPresentataMapper risorsaPresentataMapper;
    private final JobRepository jobRepository;
    private final GestioneUtentiCache gestioneUtentiCache;

    @Value("${skillsMapping.getAllUsersWithSkills}")
    private String skillsMappingUrl;

    @Override
    @Transactional
    public RisorsaPresentataDto createRisorsaPresentata(RisorsaPresentataDto risorsaDto, HeaderParams headerParams) throws NservicesException {
        log.info("Creazione di una nuova risorsa presentata per job [{}] per utente [{}]",
                risorsaDto.getIdJob(), headerParams.getUsername());

        // Verifica che il Job esista
        Job job = jobRepository.findById(risorsaDto.getIdJob())
                .orElseThrow(() -> new NservicesException("Job non trovato con ID: " + risorsaDto.getIdJob(), 404));

        // Converti DTO in entità
        RisorsaPresentata risorsa = risorsaPresentataMapper.toEntity(risorsaDto);
        risorsa.setJob(job);
        risorsa.setFeedback(null); // Feedback sempre null nella create


        // Salva l'entità
        RisorsaPresentata savedRisorsa = risorsaPresentataRepository.save(risorsa);
        log.info("Risorsa presentata salvata con ID: {}", savedRisorsa.getId());

        return risorsaPresentataMapper.toDto(savedRisorsa);
    }

    @Override
    @Transactional
    public RisorsaPresentataDto updateRisorsaPresentata(Integer id, RisorsaPresentataDto risorsaDto, HeaderParams headerParams) throws NservicesException {
        log.info("Aggiornamento risorsa presentata con ID [{}] per utente [{}]", id, headerParams.getUsername());

        // Trova la risorsa esistente
        RisorsaPresentata risorsa = risorsaPresentataRepository.findById(id)
                .orElseThrow(() -> new NservicesException("Risorsa presentata non trovata con ID: " + id, 404));

        // Verifica che il Job esista
        Job job = jobRepository.findById(risorsaDto.getIdJob())
                .orElseThrow(() -> new NservicesException("Job non trovato con ID: " + risorsaDto.getIdJob(), 404));

        // Aggiorna i campi
        risorsaPresentataMapper.updateFromDto(risorsaDto, risorsa);
        risorsa.setJob(job);

        // Salva l'aggiornamento
        RisorsaPresentata updatedRisorsa = risorsaPresentataRepository.save(risorsa);
        log.info("Risorsa presentata aggiornata con ID: {}", updatedRisorsa.getId());

        return risorsaPresentataMapper.toDto(updatedRisorsa);
    }

    @Override
    @Transactional
    public void deleteRisorsaPresentata(Integer id, HeaderParams headerParams) throws NservicesException {
        log.info("Eliminazione risorsa presentata con ID [{}] per utente [{}]", id, headerParams.getUsername());

        // Verifica che la risorsa esista
        RisorsaPresentata risorsa = risorsaPresentataRepository.findById(id)
                .orElseThrow(() -> new NservicesException("Risorsa presentata non trovata con ID: " + id, 404));

        // Elimina solo il record di RisorsaPresentata
        risorsaPresentataRepository.delete(risorsa);
        log.info("Risorsa presentata con ID [{}] eliminata con successo", id);
    }


    @Override
    @Transactional(readOnly = true)
    public List<RisorsaPresentataDto> findAllRisorsePresentateByIdJob(Integer id, HeaderParams headerParams) throws NservicesException {
        log.info("Recupero risorse presentate con ID JOB [{}] per utente [{}]", id, headerParams.getUsername());

        // Trova le risorse presentate esistenti
        List<RisorsaPresentata> risorsePres = risorsaPresentataRepository.findByJob_Id(id);

        if (risorsePres.isEmpty()) {
            log.info("Nessuna risorsa presentata per il job con id [{}]", id);
            return List.of(); // Restituisci una lista vuota
        }

        // Converti la lista di entità in una lista di DTO
        List<RisorsaPresentataDto> risorsePresDto = risorsaPresentataMapper.toDtoList(risorsePres);

        // Popola nome e cognome per ogni DTO
        for (RisorsaPresentataDto risorsaDto : risorsePresDto) {
            UserInfoDto userInfo = gestioneUtentiCache.getUser(risorsaDto.getIdUtente());
            if (userInfo != null) {
                risorsaDto.setNome(userInfo.getName());
                risorsaDto.setCognome(userInfo.getLastname());
            } else {
                log.warn("Impossibile recuperare informazioni per l'utente con ID [{}]", risorsaDto.getIdUtente());
                risorsaDto.setNome(null);
                risorsaDto.setCognome(null);
            }
        }

        return risorsePresDto;
    }

    @Override
    @Transactional
    public List<RisorsaPresentataDto> generateRisorsePresentateFromJob(Integer idJob, HeaderParams headerParams) throws NservicesException {
        log.info("Creazione massiva di risorse presentate per job [{}] per utente [{}]", idJob, headerParams.getUsername());

        Job job = jobRepository.findById(idJob)
                .orElseThrow(() -> new NservicesException("Job non trovato con ID: " + idJob, 404));

        deleteRisorsePresentateByIdJob(idJob, headerParams);

        // Chiamata a Skill Mapping e gestione lista
        List<UserSkillsDto> userSkillsList;
        try {
            userSkillsList = RestUtils.callApiWithExchangeForList(
                    headerParams,
                    skillsMappingUrl,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<UserSkillsDto>>() {}
            );

            if (userSkillsList == null) {
                log.warn("Risposta del servizio gestione-skills non contiene dati per i dipendenti");
                return List.of();
            }
        } catch (HttpClientErrorException e) {
            log.error("Errore HTTP dal servizio: status={}, response={}", e.getStatusCode(), e.getResponseBodyAsString());
            throw new NservicesException("Errore durante il recupero delle informazioni dell'utente: " + e.getStatusCode(), e.getStatusCode().value());
        } catch (Exception e) {
            log.error("Errore generico durante la chiamata: {}", e.getMessage(), e);
            throw new NservicesException("Errore durante il recupero delle informazioni dell'utente", 500);
        }

        // Crea la lista di RisorsaPresentataDto da aggiungere alla fine nella tabella
        List<RisorsaPresentataDto> createdRisorse = new ArrayList<>();

        // Itera su ogni FiguraProfessionale del Job
        if (job.getFigureProfessionali() != null && !job.getFigureProfessionali().isEmpty()) {
            for (FiguraProfessionale figura : job.getFigureProfessionali()) {
                // Raccogli le competenze specifiche di questa FiguraProfessionale
                List<String> requiredSkills = new ArrayList<>();
                if (figura.getMustHave() != null) {
                    requiredSkills.addAll(figura.getMustHave().keySet());
                }
                if (figura.getNiceToHave() != null) {
                    requiredSkills.addAll(figura.getNiceToHave().keySet());
                }

                if (requiredSkills.isEmpty()) {
                    log.info("Nessuna competenza (mustHave o niceToHave) trovata per la FiguraProfessionale [{}] del job [{}]", figura.getId(), idJob);
                    continue; // Salta questa FiguraProfessionale
                }

                // Esegui il confronto per ogni utente
                for (UserSkillsDto utente : userSkillsList) {
                    if (utente.getSkills() == null || utente.getSkills().isEmpty()) {
                        continue; // Salta se l'utente non ha competenze
                    }

                    // Calcola la percentuale di corrispondenza
                    long matchingSkills = utente.getSkills().stream()
                            .filter(skill -> requiredSkills.contains(skill.getName()))
                            .count();
                    if (matchingSkills == 0) {
                        continue; // Salta se nessuna competenza corrisponde
                    }

                    // Ricava la percentuale sulla base degli elementi trovati
                    double percentualeCorrispondenza = (double) matchingSkills / requiredSkills.size() * 100;

                    UserInfoDto userInfo = gestioneUtentiCache.getUser(utente.getEmail());

                    // Crea una nuova RisorsaPresentata
                    RisorsaPresentataDto risorsaDto = new RisorsaPresentataDto();
                    risorsaDto.setIdJob(idJob);
                    risorsaDto.setIdUtente(userInfo.getId());
                    risorsaDto.setCosto(BigDecimal.ZERO); // Costo fisso a 0 come richiesto
                    risorsaDto.setPercentualeCorrispondenza(BigDecimal.valueOf(percentualeCorrispondenza));
                    risorsaDto.setFeedback(null); // Feedback null come richiesto
                    risorsaDto.setIdFiguraProfessionale(figura.getId()); // Imposta l'ID della FiguraProfessionale corrente

                    // Salva la risorsa utilizzando il metodo esistente
                    RisorsaPresentataDto savedRisorsa = createRisorsaPresentata(risorsaDto, headerParams);
                    createdRisorse.add(savedRisorsa);
                }
            }
        } else {
            log.info("Nessuna FiguraProfessionale trovata per il job [{}]", idJob);
            return List.of();
        }
        log.info("Create {} risorse presentate per il job [{}]", createdRisorse.size(), idJob);
        return createdRisorse;
    }

    @Override
    @Transactional
    public void deleteRisorsePresentateByIdJob(Integer idJob, HeaderParams headerParams) throws NservicesException {
        log.info("Eliminazione di tutte le risorse presentate per job con ID [{}] per utente [{}]", idJob, headerParams.getUsername());

        List<RisorsaPresentata> risorse = risorsaPresentataRepository.findByJob_Id(idJob);
        if (risorse.isEmpty()) {
            log.info("Nessuna risorsa presentata trovata per il job con ID [{}]", idJob);
        } else {
            risorsaPresentataRepository.deleteAll(risorse);
            log.info("Eliminate {} risorse presentate per il job con ID [{}]", risorse.size(), idJob);
        }
    }
}
