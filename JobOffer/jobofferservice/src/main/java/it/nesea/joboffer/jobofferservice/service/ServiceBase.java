package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.common.json.ErrorResponse;
import it.nesea.joboffer.jobofferservice.exception.JobOfferGenericException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public abstract class ServiceBase {

    protected Environment env;

    protected void validationError(String errorMessage, int code) {
        ErrorResponse error = getErrorResponse(errorMessage);
        throw new JobOfferGenericException(code, error);
    }

    protected void validationError(String errorMessage, int code, String parametro) {
        ErrorResponse error = getErrorResponse(errorMessage, parametro);
        throw new JobOfferGenericException(code, error);
    }

    protected ErrorResponse getErrorResponse(String errorMessage) {
        List<String> details = new ArrayList<>();
        details.add(errorMessage);
        String validationErrorMsg = env.getProperty("validation.error.message");
        log.info("Messaggio: {}", validationErrorMsg);
        return new ErrorResponse(env.getProperty("validation.error.message"), details);
    }

    protected ErrorResponse getErrorResponse(String errorMessage, String parametro) {
        List<String> details = new ArrayList<>();
        errorMessage = errorMessage.replaceFirst("@ID@", parametro);
        details.add(errorMessage);
        String validationErrorMsg = env.getProperty("validation.error.message");
        log.info("Messaggio: {}", validationErrorMsg);
        return new ErrorResponse(env.getProperty("validation.error.message"), details);
    }

    @Autowired
    public void setEnv(Environment env) {
        this.env = env;
    }

}
