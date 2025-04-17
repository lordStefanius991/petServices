package it.nesea.nservices.joboffer.service.impl;

import it.nesea.nservices.common.dto.HeaderParams;
import it.nesea.nservices.common.exception.NservicesException;
import it.nesea.nservices.joboffer.dto.JobDto;
import it.nesea.nservices.joboffer.dto.RisorsaPresentataDto;
import it.nesea.nservices.joboffer.entity.Job;
import it.nesea.nservices.joboffer.entity.RisorsaPresentata;
import it.nesea.nservices.joboffer.mapper.RisorsaPresentataMapper;
import it.nesea.nservices.joboffer.repository.JobRepository;
import it.nesea.nservices.joboffer.repository.RisorsaPresentataRepository;
import it.nesea.nservices.joboffer.service.RisorsaPresentataService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class RisorsaPresentataServiceImpl implements RisorsaPresentataService {

    private final RisorsaPresentataRepository risorsaPresentataRepository;
    private final RisorsaPresentataMapper risorsaPresentataMapper;
    private final JobRepository jobRepository;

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

        // Calcolo della percentuale_corrispondenza (da implementare)
        risorsa.setPercentualeCorrispondenza(BigDecimal.ZERO); // Valore placeholder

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

        // Calcolo della percentuale_corrispondenza (da implementare)
        risorsa.setPercentualeCorrispondenza(BigDecimal.ZERO); // Valore placeholder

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

        // Trova la risorsa presentata esistente
        List<RisorsaPresentata> risorsePres = risorsaPresentataRepository.findByJob_Id(id);

        if (risorsePres.isEmpty()) {
            log.info("Nessuna risorsa presentata per il job con id [{}]", id);
            return List.of(); // Restituisci una lista vuota
        }

        // Converti la lista di entità in una lista di DTO
        List<RisorsaPresentataDto> risorsePresDto = risorsaPresentataMapper.toDtoList(risorsePres);

        return risorsePresDto;
    }
}