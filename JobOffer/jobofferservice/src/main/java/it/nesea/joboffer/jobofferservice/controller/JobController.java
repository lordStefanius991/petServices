package it.nesea.joboffer.jobofferservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import it.nesea.joboffer.jobofferservice.controller.request.InsertJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.ListaJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.ListaStatoJobRequest;
import it.nesea.joboffer.jobofferservice.controller.request.PresentaRisorseRequest;
import it.nesea.joboffer.jobofferservice.controller.response.*;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Tag(name = "Gestione Job API")
public interface JobController {

    @Operation(summary = "${sayhello.summary}", description = "${sayhello.description}")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "OK", content = {
            @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = BaseResponse.class)) }),
            @ApiResponse(responseCode = "401", description = "UNAUTHORIZED", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }) })
    @GetMapping(value = "/sayhello", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<BaseResponse> sayhello(@RequestParam(value = "name") String name);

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

    @Operation(summary = "${listajob.summary}", description = "${listajob.description}")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "OK", content = {
            @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ListaJobResponse.class)) }),
            @ApiResponse(responseCode = "400", description = "BAD REQUEST", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "401", description = "UNAUTHORIZED", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }) })
    @PostMapping(value = "/listajob", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ListaJobResponse> getAllJob(@RequestBody @Valid ListaJobRequest listaJobRequest);

    @Operation(summary = "${listajobopen.summary}", description = "${listajobopen.description}")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "OK", content = {
            @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ListaJobResponse.class)) }),
            @ApiResponse(responseCode = "400", description = "BAD REQUEST", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "401", description = "UNAUTHORIZED", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }) })
    @PostMapping(value = "/listastatojob", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ListaJobResponse> getAllJobOpen(@RequestBody @Valid ListaStatoJobRequest listaStatoJobRequest);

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

    @Operation(summary = "${presentarisorse.summary}", description = "${presentarisorse.description}")
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "OK", content = {
            @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = PresentaRisorseResponse.class)) }),
            @ApiResponse(responseCode = "400", description = "BAD REQUEST", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "401", description = "UNAUTHORIZED", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }),
            @ApiResponse(responseCode = "500", description = "INTERNAL SERVER ERROR", content = {
                    @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ErrorResponse.class)) }) })
    @PutMapping(value = "/modifica", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<PresentaRisorseResponse> presentaRisorse(
            @RequestBody @Valid PresentaRisorseRequest presentaRisorseRequest);
}
