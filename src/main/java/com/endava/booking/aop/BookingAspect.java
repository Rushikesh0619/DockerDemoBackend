package com.endava.booking.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Slf4j
@Component
public class BookingAspect {
    @Pointcut("execution(* com.endava.booking.controller.*.*(..))")
    public void controllerMethods() {}
    
    @AfterThrowing(pointcut = "controllerMethods()", throwing = "ex")
    public void afterException(JoinPoint joinPoint, Exception ex) {
        log.error("Booking logs: ", joinPoint.getSignature(), ex.getCause(), ex.getMessage());
    }
    
    @AfterReturning(pointcut = "controllerMethods()", returning = "result")
    public void afterReturning(JoinPoint joinPoint, ResponseEntity<?> result) {
        if (result.getStatusCode().is2xxSuccessful()) {
            log.info("Task succesful", joinPoint.getSignature(), result.getBody());
        } else {
            log.warn("Task failed", joinPoint.getSignature(), result.getStatusCode());
        }
    }
}

