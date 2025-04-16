package it.nesea.nservices.joboffer.controller;

import it.nesea.nservices.common.aop.Authorize;
import it.nesea.nservices.common.aop.CheckEndpointPermission;
import it.nesea.nservices.common.dto.BaseResponse;
import it.nesea.nservices.common.dto.HeaderParams;
import it.nesea.nservices.common.exception.NservicesException;
import it.nesea.nservices.common.utils.ConstantUtils;
import it.nesea.nservices.joboffer.dto.*;
import it.nesea.nservices.joboffer.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/jobs")
@Slf4j
public class JobController {

    private final JobService jobService;

    @Authorize
    @CheckEndpointPermission
    @PostMapping
    public ResponseEntity<BaseResponse<JobDto>> createJob(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username,
            @Valid @RequestBody JobDto jobDto) throws NservicesException {
        log.info("Ricevuta richiesta per creare una nuova job offer per utente [{}]", username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        JobDto savedJob = jobService.createJob(jobDto, headerParams);
        log.info("Job offer creata con successo: {}", savedJob);
        return ResponseEntity.ok(BaseResponse.ok(savedJob));
    }

    @Authorize
    @CheckEndpointPermission
    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<JobDto>> updateJob(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username,
            @PathVariable Integer id,
            @Valid @RequestBody JobDto jobDto) throws NservicesException {
        log.info("Ricevuta richiesta per aggiornare la job offer con ID [{}] per utente [{}]", id, username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        JobDto updatedJob = jobService.updateJob(id, jobDto, headerParams);
        log.info("Job offer aggiornata con successo: {}", updatedJob);
        return ResponseEntity.ok(BaseResponse.ok(updatedJob));
    }

    @Authorize
    @CheckEndpointPermission
    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> deleteJob(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username,
            @PathVariable Integer id) throws NservicesException {
        log.info("Ricevuta richiesta per eliminare la job offer con ID [{}] per utente [{}]", id, username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        jobService.deleteJob(id, headerParams);
        log.info("Job offer con ID [{}] eliminata con successo", id);
        return ResponseEntity.ok(BaseResponse.ok(null));
    }

    @Authorize
    @CheckEndpointPermission
    @GetMapping("/single/{id}")
    public ResponseEntity<BaseResponse<JobDto>> getJobById(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username,
            @PathVariable Integer id) throws NservicesException {
        log.info("Ricevuta richiesta per recuperare la job offer con ID [{}] per utente [{}]", id, username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        JobDto job = jobService.getJobById(id, headerParams);
        log.info("Job offer recuperata con successo: {}", job);
        return ResponseEntity.ok(BaseResponse.ok(job));
    }

    @Authorize
    @CheckEndpointPermission
    @PostMapping("/search")
    public ResponseEntity<BaseResponse<List<JobDto>>> searchJobsByFilters(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username,
            @Valid @RequestBody(required = false) FiltroRicercaDto filtri) throws NservicesException {
        log.info("Ricevuta richiesta per ricerca job con filtri: {} per utente [{}]", filtri, username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        Short prioritaId = filtri != null ? filtri.getIdPriorita() : null;
        Short idTipologia = filtri != null ? filtri.getIdTipologia() : null;
        List<CompetenzaDto> competenze = filtri != null ? filtri.getCompetenze() : null;
        List<JobDto> jobs = jobService.searchJobsByFilters(prioritaId, idTipologia, competenze, headerParams);
        log.info("Job recuperate con successo: {}", jobs);
        return ResponseEntity.ok(BaseResponse.ok(jobs));
    }

    @Authorize
    @CheckEndpointPermission
    @GetMapping("/tipologie")
    public ResponseEntity<BaseResponse<List<TipologiaFiguraProfessionaleDto>>> findAllTipologiaFiguraProfessionale(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username) throws NservicesException {
        log.info("Ricevuta richiesta per recuperare tutte le tipologie di figura professionale per utente [{}]", username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        List<TipologiaFiguraProfessionaleDto> tipologie = jobService.findAllTipologiaFiguraProfessionale(headerParams);
        log.info("Tipologie recuperate con successo: {}", tipologie.size());
        return ResponseEntity.ok(BaseResponse.ok(tipologie));
    }

    @Authorize
    @CheckEndpointPermission
    @GetMapping("/priorita")
    public ResponseEntity<BaseResponse<List<PrioritaDto>>> findAllPriorita(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username) throws NservicesException {
        log.info("Ricevuta richiesta per recuperare tutte le priorità per utente [{}]", username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        List<PrioritaDto> priorita = jobService.findAllPriorita(headerParams);
        log.info("Priorità recuperate con successo: {}", priorita.size());
        return ResponseEntity.ok(BaseResponse.ok(priorita));
    }

    @Authorize
    @CheckEndpointPermission
    @GetMapping("/stati")
    public ResponseEntity<BaseResponse<List<StatoDto>>> findAllStato(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username) throws NservicesException {
        log.info("Ricevuta richiesta per recuperare tutti gli stati per utente [{}]", username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        List<StatoDto> stati = jobService.findAllStato(headerParams);
        log.info("Stati recuperati con successo: {}", stati.size());
        return ResponseEntity.ok(BaseResponse.ok(stati));
    }


}