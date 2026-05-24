package org.example.ss7btvn4.aspect;

import lombok.extern.slf4j.Slf4j;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LogginAspect {
    @AfterThrowing(
            pointcut = "execution(* org.example.ss7btvn4.service..*(..))",
            throwing = "ex"
    )
    public void logServiceException(
            JoinPoint joinPoint,
            Exception ex
    ) {

        log.error(
                "Exception tại method: {} | Message: {}",
                joinPoint.getSignature().toShortString(),
                ex.getMessage()
        );
    }

}
