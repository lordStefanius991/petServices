package it.nesea.joboffer.jobofferservice.exception;

import it.nesea.joboffer.jobofferservice.util.AuthenticationPropagation;
import org.springframework.security.authentication.InternalAuthenticationServiceException;

public class JobOfferLoginException extends InternalAuthenticationServiceException {

    private final AuthenticationPropagation propagation;

    public JobOfferLoginException(String msg, Throwable cause, AuthenticationPropagation propagation) {
        super(msg, cause);
        this.propagation = propagation;
    }

    public JobOfferLoginException(String msg, AuthenticationPropagation propagation) {
        super(msg);
        this.propagation = propagation;
    }

    public AuthenticationPropagation getPropagation() {
        return propagation;
    }
}
