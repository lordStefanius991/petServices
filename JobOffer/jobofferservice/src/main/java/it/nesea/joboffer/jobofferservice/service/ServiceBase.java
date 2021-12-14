package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.jobofferservice.controller.response.ErrorResponse;
import it.nesea.joboffer.jobofferservice.exception.JobOfferGenericException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;

import java.util.ArrayList;
import java.util.List;

public abstract class ServiceBase {

    protected Environment env;

    protected void validationError(String errorMessage, int code) {
        ErrorResponse error = getErrorResponse(errorMessage);
        throw new JobOfferGenericException(code, error);
    }

    protected ErrorResponse getErrorResponse(String errorMessage) {
        List<String> details = new ArrayList<>();
        details.add(errorMessage);
        return new ErrorResponse(env.getProperty("validation.error.message"), details);
    }

    @Autowired
    public void setEnv(Environment env) {
        this.env = env;
    }

}
