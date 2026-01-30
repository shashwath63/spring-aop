package com.example.spring_boot_rest.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);
    // takes return type, class-name.method-name(args)
    @Before("execution(* com.example.spring_boot_rest.service.JobService.getJob(..)) || execution(* com.example.spring_boot_rest.service.JobService.updateJob(..))")
    private void logMethodCall(JoinPoint jp){
        LOGGER.info("Method called " + jp.getSignature().getName());
    }
    @After("execution(* com.example.spring_boot_rest.service.JobService.getJob(..)) || execution(* com.example.spring_boot_rest.service.JobService.updateJob(..))")
    private void logMethodExecuted(JoinPoint jp){
        LOGGER.info("Method executed " + jp.getSignature().getName());
    }

    @AfterThrowing("execution(* com.example.spring_boot_rest.service.JobService.getJob(..)) || execution(* com.example.spring_boot_rest.service.JobService.updateJob(..))")
    private void logMethodCrash(JoinPoint jp){
        LOGGER.info("Method crashed " + jp.getSignature().getName());
    }
    @AfterReturning("execution(* com.example.spring_boot_rest.service.JobService.getJob(..)) || execution(* com.example.spring_boot_rest.service.JobService.updateJob(..))")
    private void logMethodExecutedSuccessfully(JoinPoint jp){
        LOGGER.info("Method Executed Successfully " + jp.getSignature().getName());
    }
}
