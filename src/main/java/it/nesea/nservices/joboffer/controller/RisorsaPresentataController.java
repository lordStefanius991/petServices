package it.nesea.nservices.joboffer.controller;

import it.nesea.nservices.common.aop.Authorize;
import it.nesea.nservices.common.aop.CheckEndpointPermission;
import it.nesea.nservices.common.dto.BaseResponse;
import it.nesea.nservices.common.dto.HeaderParams;
import it.nesea.nservices.common.exception.NservicesException;
import it.nesea.nservices.common.utils.ConstantUtils;
import it.nesea.nservices.joboffer.dto.JobDto;
import it.nesea.nservices.joboffer.dto.RisorsaPresentataDto;
import it.nesea.nservices.joboffer.service.RisorsaPresentataService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/risorse-presentate")
@Slf4j
public class RisorsaPresentataController {

    private final RisorsaPresentataService risorsaPresentataService;

    @Authorize
    @CheckEndpointPermission
    @PostMapping
    public ResponseEntity<BaseResponse<RisorsaPresentataDto>> createRisorsaPresentata(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username,
            @Valid @RequestBody RisorsaPresentataDto risorsaDto) throws NservicesException {
        log.info("Ricevuta richiesta per creare una nuova risorsa presentata per job [{}] per utente [{}]",
                risorsaDto.getIdJob(), username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        RisorsaPresentataDto savedRisorsa = risorsaPresentataService.createRisorsaPresentata(risorsaDto, headerParams);
        log.info("Risorsa presentata creata con successo: {}", savedRisorsa);
        return ResponseEntity.ok(BaseResponse.ok(savedRisorsa));
    }

    @Authorize
    @CheckEndpointPermission
    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<RisorsaPresentataDto>> updateRisorsaPresentata(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username,
            @PathVariable Integer id,
            @Valid @RequestBody RisorsaPresentataDto risorsaDto) throws NservicesException {
        log.info("Ricevuta richiesta per aggiornare la risorsa presentata con ID [{}] per utente [{}]", id, username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        RisorsaPresentataDto updatedRisorsa = risorsaPresentataService.updateRisorsaPresentata(id, risorsaDto, headerParams);
        log.info("Risorsa presentata aggiornata con successo: {}", updatedRisorsa);
        return ResponseEntity.ok(BaseResponse.ok(updatedRisorsa));
    }

    @Authorize
    @CheckEndpointPermission
    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> deleteRisorsaPresentata(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username,
            @PathVariable Integer id) throws NservicesException {
        log.info("Ricevuta richiesta per eliminare la risorsa presentata con ID [{}] per utente [{}]", id, username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        risorsaPresentataService.deleteRisorsaPresentata(id, headerParams);
        log.info("Risorsa presentata con ID [{}] eliminata con successo", id);
        return ResponseEntity.ok(BaseResponse.ok(null));
    }

    @Authorize
    @CheckEndpointPermission
    @GetMapping("/all/{id}")
    public ResponseEntity<BaseResponse<List<RisorsaPresentataDto>>> findAllRisorsePresentateByIdJob(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username,
            @PathVariable Integer id) throws NservicesException {
        log.info("Ricevuta richiesta per recuperare tutte le Risorse Presentate con Job ID [{}] per utente [{}]", id, username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        List<RisorsaPresentataDto> risorsePresentate = risorsaPresentataService.findAllRisorsePresentateByIdJob(id, headerParams);
        log.info("Risorse Presentate recuperate con successo: {}", risorsePresentate);
        return ResponseEntity.ok(BaseResponse.ok(risorsePresentate));
    }



    @Authorize
    //@CheckEndpointPermission
    @PostMapping("/generate-from-job/{idJob}")
    public ResponseEntity<BaseResponse<List<RisorsaPresentataDto>>> generateRisorsePresentateFromJob(
            @RequestHeader(ConstantUtils.AUTHORIZATION) String token,
            @RequestHeader(ConstantUtils.ACCESS_TOKEN) String accessToken,
            @RequestHeader(ConstantUtils.USERNAME) String username,
            @PathVariable Integer idJob) throws NservicesException {
        log.info("Ricevuta richiesta per generare risorse presentate per job [{}] per utente [{}]", idJob, username);
        HeaderParams headerParams = new HeaderParams(token, accessToken, username);
        List<RisorsaPresentataDto> createdRisorse = risorsaPresentataService.generateRisorsePresentateFromJob(idJob, headerParams);
        log.info("Generate {} risorse presentate per il job [{}]", createdRisorse.size(), idJob);
        return ResponseEntity.ok(BaseResponse.ok(createdRisorse));
    }


}