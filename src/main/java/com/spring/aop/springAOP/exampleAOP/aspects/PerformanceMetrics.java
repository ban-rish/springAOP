package com.spring.aop.springAOP.exampleAOP.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

@Configuration
@Aspect
public class PerformanceMetrics {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Around("execution(* com.spring.aop.springAOP.exampleAOP.*.*.*(..))")
    public Object calculateExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        //start execution time
        long startTime = System.currentTimeMillis();
        //executing methods
        Object resultValue= proceedingJoinPoint.proceed();
        //stop execution time
        long stopTime = System.currentTimeMillis();
        long executionTime = stopTime - startTime;

        logger.info("Around Aspect - Business Service - Execution time for {} is {} ms", proceedingJoinPoint.getSignature().getName(), executionTime);

        return resultValue;
    }

    @Around("com.spring.aop.springAOP.exampleAOP.aspects.CommonPointcutConfiguration.trackTimeAnnotation()")
    public Object calculateDataServiceExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        //start execution time
        long startTime = System.currentTimeMillis();
        //executing methods
        Object resultValue= proceedingJoinPoint.proceed();
        //stop execution time
        long stopTime = System.currentTimeMillis();
        long executionTime = stopTime - startTime;

        logger.info("Around Aspect - Data Service - Execution time for {} is {} ms", proceedingJoinPoint.getSignature().getName(), executionTime);

        return resultValue;
    }
}
