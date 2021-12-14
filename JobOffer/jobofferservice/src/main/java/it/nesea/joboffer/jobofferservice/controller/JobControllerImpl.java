package it.nesea.joboffer.jobofferservice.controller;

import it.nesea.joboffer.jobofferservice.controller.request.InsertJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.ListaStatoJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.ModificaJobRequest;
import it.nesea.joboffer.jobofferservice.controller.response.CancellaJobResponse;
import it.nesea.joboffer.jobofferservice.controller.response.InsertJobResponse;
import it.nesea.joboffer.jobofferservice.controller.response.ListaClientiResponse;
import it.nesea.joboffer.jobofferservice.controller.response.ListaJobResponse;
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
                listaStatoJobRequest.getLimit()));
        response.setMessage("OK");
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ListaClientiResponse> getAllClienti() {
        ListaClientiResponse response = new ListaClientiResponse();
        response.setListaClienti(jobService.getAllClienti());
        return ResponseEntity.ok(response);
    }

//    @Override
//    public ResponseEntity<PresentaRisorseResponse> presentaRisorse(PresentaRisorseRequest presentaRisorseRequest) {
//        PresentaRisorseResponse response = new PresentaRisorseResponse();
//        jobService.modificaPresentaRisorse(presentaRisorseRequest.getJobId(),
//                presentaRisorseRequest.getFiguraId(),
//                presentaRisorseRequest.getNome(),
//                presentaRisorseRequest.getCognome(),
//                presentaRisorseRequest.getCosto());
//        response.setMessage("OK");
//        return ResponseEntity.ok(response);
//    }

    @Override
    public ResponseEntity<InsertJobResponse> modificaJob(@Valid ModificaJobRequest modificaJobRequest) {
        InsertJobResponse response = new InsertJobResponse();
        jobService.modifica(modificaJobRequest.getJobData(), modificaJobRequest.getJobId(), modificaJobRequest.getStato());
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

}
