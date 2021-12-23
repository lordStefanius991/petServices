package it.nesea.joboffer.jobofferservice.controller;


import it.nesea.joboffer.common.json.ErrorResponse;
import it.nesea.joboffer.jobofferservice.controller.request.LoginRequest;
import it.nesea.joboffer.jobofferservice.controller.response.LoginResponse;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;

public interface LoginController {

    @PostMapping(value = "/login", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest loginRequest);

}
