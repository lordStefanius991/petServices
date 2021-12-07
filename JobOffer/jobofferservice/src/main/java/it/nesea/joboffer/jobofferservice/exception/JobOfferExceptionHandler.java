package it.nesea.joboffer.jobofferservice.exception;

import it.nesea.joboffer.jobofferservice.controller.response.ErrorResponse;
import it.nesea.joboffer.jobofferservice.util.CommonUtil;
import it.nesea.joboffer.jobofferservice.util.PasswdFormalValidation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Slf4j
@RestControllerAdvice
public class JobOfferExceptionHandler extends ResponseEntityExceptionHandler {

    private Environment env;

    @ExceptionHandler(JobOfferGenericException.class)
    public final ResponseEntity<Object> handleParixException(JobOfferGenericException ex, WebRequest request){
        log.error("Chiamata al servizio conclusa con errore:\n {}", ex.getErrorResponse().toString()+"\n"+ex.getOriginalStackTrace());
        return new ResponseEntity<>(ex.getErrorResponse(), HttpStatus.valueOf(ex.getCode()));
    }

    @ExceptionHandler(Exception.class)
    public final ResponseEntity<Object> handleAllExceptions(Exception ex, WebRequest request) {
        List<String> details = new ArrayList<>();
        log.error("Chiamata al servizio conclusa con errore:\n {}", CommonUtil.getStackTrace(ex));
        details.add(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
        ErrorResponse error = new ErrorResponse("Internal Server Error", details);
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
        List<String> details = new ArrayList<>();
        for(ObjectError error : ex.getBindingResult().getAllErrors()) {
            if (error.getCode() != null &&
                    error.getCode().equals(PasswdFormalValidation.class.getSimpleName())) {
                details.add(error.getDefaultMessage());
                continue;
            }

            details.add(env.getProperty(Objects.requireNonNull(error.getDefaultMessage())));
        }
        ErrorResponse error = new ErrorResponse(env.getProperty("validation.error.message"), details);
        log.debug("Ci sono errori di validazione "+error);
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public final ResponseEntity<Object> handleAccessDeniedException(AccessDeniedException ex, WebRequest request) {
        List<String> details = new ArrayList<>();
        log.error(CommonUtil.getStackTrace(ex));
        details.add(ex.getMessage());
        ErrorResponse error = new ErrorResponse(HttpStatus.UNAUTHORIZED.getReasonPhrase(), details);
        return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
    }


    @Autowired
    public void setEnv(Environment env) {
        this.env = env;
    }
}
