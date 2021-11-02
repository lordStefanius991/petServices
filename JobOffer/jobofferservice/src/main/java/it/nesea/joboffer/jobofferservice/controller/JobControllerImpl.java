package it.nesea.joboffer.jobofferservice.controller;

import it.nesea.joboffer.jobofferservice.controller.response.BaseResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/job")
public class JobControllerImpl implements JobController{

    @Override
    public ResponseEntity<BaseResponse> sayhello(String name) {
        log.info("Entro");
        BaseResponse response = new BaseResponse();
        response.setMessage("Ciao "+name);
        log.info("Esco");
        return ResponseEntity.ok(response);
    }
}
