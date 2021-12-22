package it.nesea.joboffer.jobofferservice.controller;

import it.nesea.joboffer.jobofferservice.controller.request.LoginRequest;
import it.nesea.joboffer.jobofferservice.controller.response.LoginResponse;
import it.nesea.joboffer.jobofferservice.database.model.User;
import it.nesea.joboffer.jobofferservice.service.LoginService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/")
public class LoginControllerImpl implements LoginController{

    private LoginService loginService;

    @Override
    public ResponseEntity<LoginResponse> login(LoginRequest loginRequest) {
        LoginResponse response = new LoginResponse();
        Optional<User> userOpt = loginService.login(loginRequest.getUsername(), loginRequest.getPassword());
        int code = HttpStatus.OK.value();
        if (userOpt.isPresent()){
            response.setMessage("OK");
            response.setUser(userOpt.get());
        }else {
            response.setMessage("Autenticazione fallita");
            code = HttpStatus.UNAUTHORIZED.value();
        }

        return new ResponseEntity<>(response, HttpStatus.valueOf(code));
    }
}
