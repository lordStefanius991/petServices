package it.nesea.joboffer.jobofferservice.controller;

import it.nesea.joboffer.jobofferservice.controller.request.InsertJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.ListaStatoJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.ModificaJobRequest;
import it.nesea.joboffer.jobofferservice.controller.response.*;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

public interface JobController {

    @PostMapping(value = "/insert", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<InsertJobResponse> insertJob(@RequestBody @Valid InsertJobRequest insertJobRequest);

    @PostMapping(value = "/listastatojob", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ListaJobResponse> getStatoJob(@RequestBody @Valid ListaStatoJobRequest listaStatoJobRequest);

    @PostMapping(value = "/listaclienti", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ListaClientiResponse> getAllClienti();

    @PutMapping(value = "/modifica", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ModificaJobResponse> modificaJob(
            @RequestBody @Valid ModificaJobRequest modificaJobRequest);

    @DeleteMapping(value = "/cancella", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CancellaJobResponse> cancella(@RequestParam(value = "jobId") Integer jobId);

    @GetMapping(value = "/dettagliJob", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<DettagliJobResponse> dettagliJob(@RequestParam(value = "jobId") Integer jobId);

    @GetMapping (value = "/listalocalita", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ListaLocalitaResponse> getAllLocalita();

    @GetMapping (value = "/listastati", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ListaStatiResponse> getAllJobStato();

    @GetMapping (value = "/listacompetenze", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ListaCompetenzeResponse> getAllCompetenze();

    @GetMapping (value = "/listafigureprof", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ListaFigureProfResponse> getAllFigureProf();
}
