package it.nesea.joboffer.jobofferservice.controller;

import it.nesea.joboffer.jobofferservice.controller.request.InsertJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.ListaStatoJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.ModificaJobRequest;
import it.nesea.joboffer.jobofferservice.controller.response.*;
import it.nesea.joboffer.jobofferservice.service.JobService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/job")
public class JobControllerImpl implements JobController{

    private JobService jobService;

    @Override
    public ResponseEntity<InsertJobResponse> insertJob(@Valid InsertJobRequest insertJobRequest) {
        InsertJobResponse response = new InsertJobResponse();
        jobService.insertJob(insertJobRequest.getJobData());
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ListaJobResponse> getStatoJob(ListaStatoJobRequest listaStatoJobRequest) {
        ListaJobResponse response = new ListaJobResponse();
        response.setJobListBO(jobService.getStatoJob(listaStatoJobRequest.getStato(),
                listaStatoJobRequest.getPage(),
                listaStatoJobRequest.getLimit(),
                listaStatoJobRequest.getOrdine(),
                listaStatoJobRequest.getCampoDaOrdinare(),
                listaStatoJobRequest.getJobFilterData()));
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ListaClientiResponse> getAllClienti() {
        ListaClientiResponse response = new ListaClientiResponse();
        response.setListaClienti(jobService.getAllClienti());
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ModificaJobResponse> modificaJob(@Valid ModificaJobRequest modificaJobRequest) {
        ModificaJobResponse response = new ModificaJobResponse();
        response.setWarning(jobService.modifica(modificaJobRequest.getJobData(),
                modificaJobRequest.getJobId(), modificaJobRequest.getStato()));
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<CancellaJobResponse> cancella(Integer jobId) {
        CancellaJobResponse response = new CancellaJobResponse();
        jobService.cancellaJob(jobId);
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<DettagliJobResponse> dettagliJob(Integer jobId) {
        DettagliJobResponse response = new DettagliJobResponse();
        response.setJobDTO(jobService.getDetatagliJob(jobId));
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ListaLocalitaResponse> getAllLocalita() {
        ListaLocalitaResponse response = new ListaLocalitaResponse();
        response.setListaLocalita(jobService.getAllLocalita());
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ListaStatiResponse> getAllJobStato() {
        ListaStatiResponse response = new ListaStatiResponse();
        response.setStati(jobService.getAllStati());
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ListaCompetenzeResponse> getAllCompetenze() {
        ListaCompetenzeResponse response = new ListaCompetenzeResponse();
        response.setListaCompetenze(jobService.getAllCompetenze());
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ListaFigureProfResponse> getAllFigureProf() {
        ListaFigureProfResponse response = new ListaFigureProfResponse();
        response.setListaFigureProf(jobService.getAllFigure());
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

}
