package it.nesea.joboffer.jobofferservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import it.nesea.joboffer.jobofferservice.controller.request.InsertJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.ListaStatoJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.ModificaJobRequest;
import it.nesea.joboffer.jobofferservice.controller.response.*;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Tag(name = "Gestione Job API")
public interface JobController {

    @Operation(summary = "${insertjob.summary}", description = "${insertjob.description}")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "OK", content = {
            @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = InsertJobResponse.class)) }),
            @ApiResponse(responseCode = "400", description = "BAD REQUEST", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "401", description = "UNAUTHORIZED", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }) })
    @PostMapping(value = "/insert", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<InsertJobResponse> insertJob(@RequestBody @Valid InsertJobRequest insertJobRequest);

    @Operation(summary = "${listastatojob.summary}", description = "${listastatojob.description}")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "OK", content = {
            @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ListaJobResponse.class)) }),
            @ApiResponse(responseCode = "400", description = "BAD REQUEST", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "401", description = "UNAUTHORIZED", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }) })
    @PostMapping(value = "/listastatojob", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ListaJobResponse> getStatoJob(@RequestBody @Valid ListaStatoJobRequest listaStatoJobRequest);

    @Operation(summary = "${listaclienti.summary}", description = "${listaclienti.description}")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "OK", content = {
            @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ListaClientiResponse.class)) }),
            @ApiResponse(responseCode = "400", description = "BAD REQUEST", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "401", description = "UNAUTHORIZED", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }) })
    @PostMapping(value = "/listaclienti", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ListaClientiResponse> getAllClienti();

//    @Operation(summary = "${presentarisorse.summary}", description = "${presentarisorse.description}")
//    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "OK", content = {
//            @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = PresentaRisorseResponse.class)) }),
//            @ApiResponse(responseCode = "400", description = "BAD REQUEST", content = {
//                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
//            @ApiResponse(responseCode = "401", description = "UNAUTHORIZED", content = {
//                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
//            @ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR", content = {
//                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }) })
//    @PutMapping(value = "/presenta", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
//    ResponseEntity<PresentaRisorseResponse> presentaRisorse(
//            @RequestBody @Valid PresentaRisorseRequest presentaRisorseRequest);

    @Operation(summary = "${modifica.summary}", description = "${modifica.description}")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "OK", content = {
            @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = InsertJobResponse.class)) }),
            @ApiResponse(responseCode = "400", description = "BAD REQUEST", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "401", description = "UNAUTHORIZED", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }) })
    @PutMapping(value = "/modifica", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<InsertJobResponse> modificaJob(
            @RequestBody @Valid ModificaJobRequest modificaJobRequest);

    @Operation(summary = "${cancellajob.summary}", description = "${cancellajob.description}")
            @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "OK", content = {
            @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = CancellaJobResponse.class)) }),
            @ApiResponse(responseCode = "401", description = "UNAUTHORIZED", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }) })
    @DeleteMapping(value = "/cancella", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CancellaJobResponse> cancella(@RequestParam(value = "jobId") Integer jobId);

    @Operation(summary = "${dettaglijob.summary}", description = "${dettaglijob.description}")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "OK", content = {
            @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = CancellaJobResponse.class)) }),
            @ApiResponse(responseCode = "401", description = "UNAUTHORIZED", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }) })
    @GetMapping(value = "/dettagliJob", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<DettagliJobResponse> dettagliJob(@RequestParam(value = "jobId") Integer jobId);

}
