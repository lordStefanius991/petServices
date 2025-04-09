package it.nesea.nservices.joboffer.controller;

import it.nesea.nservices.common.aop.Authorize;
import it.nesea.nservices.common.aop.CheckEndpointPermission;
import it.nesea.nservices.common.dto.BaseResponse;
import it.nesea.nservices.common.dto.HeaderParams;
import it.nesea.nservices.common.exception.NservicesException;
import it.nesea.nservices.common.utils.ConstantUtils;
import it.nesea.nservices.joboffer.dto.JobDto;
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
    @GetMapping("/all/{clientId}")
    public ResponseEntity<BaseResponse<List<JobDto>>> getAllJobsByClient(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username,
            @PathVariable Short clientId) throws NservicesException {
        log.info("Ricevuta richiesta per recuperare tutte le job offer per cliente con ID [{}]", clientId);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        List<JobDto> jobs = jobService.getAllJobsByClientId(clientId, headerParams);
        log.info("Job offer recuperate con successo: {}", jobs);
        return ResponseEntity.ok(BaseResponse.ok(jobs));
    }


    @Authorize
    @CheckEndpointPermission
    @GetMapping("/all/priorita/{priorita}")
    public ResponseEntity<BaseResponse<List<JobDto>>> getAllJobsByPriorita(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username,
            @PathVariable Short priorita) throws NservicesException {
        log.info("Ricevuta richiesta per recuperare tutte le job offer con priorità ID [{}] per utente [{}]", priorita, username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        List<JobDto> jobs = jobService.getAllJobsByPriorita(priorita, headerParams);
        log.info("Job offer con priorità ID [{}] recuperate con successo: {}", priorita, jobs);
        return ResponseEntity.ok(BaseResponse.ok(jobs));
    }

    @GetMapping("/all/tipologia-figura-professionale/{idTipologia}")
    public ResponseEntity<BaseResponse<List<JobDto>>> getAllJobsByTipologiaFiguraProfessionale(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username,
            @PathVariable Short idTipologia) throws NservicesException {
        log.info("Ricevuta richiesta per recuperare tutte le job offer con tipologia figura professionale ID [{}] per utente [{}]", idTipologia, username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        List<JobDto> jobs = jobService.getAllJobsByTipologiaFiguraProfessionale(idTipologia, headerParams);
        log.info("Job offer con tipologia figura professionale ID [{}] recuperate con successo: {}", idTipologia, jobs);
        return ResponseEntity.ok(BaseResponse.ok(jobs));
    }


}