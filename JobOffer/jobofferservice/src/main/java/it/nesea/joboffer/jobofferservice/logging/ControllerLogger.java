package it.nesea.joboffer.jobofferservice.logging;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.CodeSignature;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
@AllArgsConstructor
public class ControllerLogger {

    /**
     * Pointcut that matches all repositories, services and Web REST endpoints.
     */
    @Pointcut("within(@org.springframework.web.bind.annotation.RestController *)")
    public void springBeanPointcut() {
        // Method is empty as this is just a Pointcut, the implementations are in the advices.
    }

    /**
     * Pointcut that matches all Spring beans in the application's main packages.
     */
    @Pointcut("within(it.nesea.joboffer.jobofferservice.controller..*)")
    public void applicationPackagePointcut() {
        // Method is empty as this is just a Pointcut, the implementations are in the advices.
    }

    /**
     * Advice that logs methods throwing exceptions.
     *
     * @param joinPoint join point for advice
     * @param e exception
     */
    @AfterThrowing(pointcut = "applicationPackagePointcut() && springBeanPointcut()", throwing = "e")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable e) {
    }

    /**
     * Advice that logs when a method is entered and exited.
     *
     * @param joinPoint join point for advice
     * @return result
     * @throws Throwable throws IllegalArgumentException
     */
    @Around("applicationPackagePointcut() && springBeanPointcut()")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {

        CodeSignature codeSignature = (CodeSignature) joinPoint.getSignature();

        Object[] args = joinPoint.getArgs();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String p : codeSignature.getParameterNames()){
            sb.append(p).append(":").append(args[i]).append(" ");
            i++;
        }

        String textReq = "Enter: ".concat(codeSignature.getDeclaringTypeName())
                        .concat(".").concat(codeSignature.getName()).concat("() with argument[s] = ")
                        .concat(sb.toString());


        log.info(textReq);

        /*log.info("Enter: {}.{}() with argument[s] = {}", codeSignature.getDeclaringTypeName(),
                codeSignature.getName(), sb);*/

        ResponseEntity<?> result = (ResponseEntity<?>) joinPoint.proceed();

        String bodyResult = "HttpStatusCode: "
                .concat(""+result.getStatusCodeValue());
        Object body = result.getBody();
        if (body != null) {
            bodyResult = bodyResult.concat(" -> ").concat(body.toString());
        }

        String textResp = "Exit: ".concat(joinPoint.getSignature().getDeclaringTypeName())
                .concat(".").concat(joinPoint.getSignature().getName())
                                .concat("() with result = ").concat(bodyResult);


        log.info(textResp);
        /*log.info("Exit: {}.{}() with result = {}", joinPoint.getSignature().getDeclaringTypeName(),
                    joinPoint.getSignature().getName(), bodyResult);*/
        return result;

    }
}
