package it.nesea.joboffer.jobofferservice.controller;

import it.nesea.joboffer.jobofferservice.controller.request.InsertJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.ListaJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.ListaStatoJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.PresentaRisorseRequest;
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
    public ResponseEntity<BaseResponse> sayhello(String name) {
        log.info("Entro");
        BaseResponse response = new BaseResponse();
        response.setMessage("Ciao "+name);
        log.info("Esco");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<InsertJobResponse> insertJob(@Valid InsertJobRequest insertJobRequest) {
        InsertJobResponse response = new InsertJobResponse();
        jobService.insertJob(insertJobRequest.getJobData());
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ListaJobResponse> getAllJob(ListaJobRequest listaJobRequest) {
        ListaJobResponse response = new ListaJobResponse();
        response.setJobListBO(jobService.getAllJob(listaJobRequest.getPage(), listaJobRequest.getLimit()));
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ListaJobResponse> getAllJobOpen(ListaStatoJobRequest listaStatoJobRequest) {
        ListaJobResponse response = new ListaJobResponse();
        response.setJobListBO(jobService.getStatoJob(listaStatoJobRequest.getStato(), listaStatoJobRequest.getPage(), listaStatoJobRequest.getLimit()));
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ListaClientiResponse> getAllClienti() {
        ListaClientiResponse response = new ListaClientiResponse();
        response.setListaClienti(jobService.getAllClienti());
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<PresentaRisorseResponse> presentaRisorse(PresentaRisorseRequest presentaRisorseRequest) {
        PresentaRisorseResponse response = new PresentaRisorseResponse();
        jobService.modificaPresentaRisorse(presentaRisorseRequest.getJobId(),
                presentaRisorseRequest.getFiguraId(),
                presentaRisorseRequest.getNome(),
                presentaRisorseRequest.getCognome(),
                presentaRisorseRequest.getCosto());
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

}
