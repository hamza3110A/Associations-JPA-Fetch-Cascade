package tn.esprit.zouitenhamza4iet_i4.exception;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

/** TP 03 - Gestion centralisee des exceptions (@AfterThrowing) sur la couche service. */
@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect {

    @Pointcut("execution(* tn.esprit.zouitenhamza4iet_i4.Services..*.*(..))")
    public void coucheService() {
    }

    @AfterThrowing(pointcut = "coucheService()", throwing = "ex")
    public void logException(JoinPoint joinPoint, Throwable ex) {
        log.error("[Hamza Zouiten] !! Exception dans {} : {} - {}",
                joinPoint.getSignature().toShortString(),
                ex.getClass().getSimpleName(),
                ex.getMessage());
    }
}