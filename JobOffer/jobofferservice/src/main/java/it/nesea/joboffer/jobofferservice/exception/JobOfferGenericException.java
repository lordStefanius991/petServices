package it.nesea.joboffer.jobofferservice.exception;

import it.nesea.joboffer.jobofferservice.controller.response.ErrorResponse;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobOfferGenericException extends RuntimeException{

    private static final long serialVersionUID = 2480947288110803979L;

    private int code;
    private String originalStackTrace = "";
    private ErrorResponse errorResponse;

    public JobOfferGenericException(int code, ErrorResponse errorResponse) {
        this.code = code;
        this.errorResponse = errorResponse;
    }

    public JobOfferGenericException(int code, ErrorResponse errorResponse, String originalStackTrace){
        this.code = code;
        this.errorResponse = errorResponse;
        this.originalStackTrace = originalStackTrace;
    }
}
