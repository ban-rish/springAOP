package com.spring.aop.springAOP.exampleAOP.aspects;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
@Aspect
public class LoggingAspect {
    private Logger logger = LoggerFactory.getLogger(getClass());

    public LoggingAspect() {
        logger.info("LoggingAspect BEAN CREATED");
    }

    @Before("com.spring.aop.springAOP.exampleAOP.aspects.CommonPointcutConfiguration.businessAndDataPackageCommonConfig()")
    public void logMethodCallBefore(JoinPoint joinPoint){
        logger.info("Before Aspect - Method called is - {}",joinPoint);
        logger.info(joinPoint.getSignature().getName());
        logger.info(Arrays.toString(joinPoint.getArgs()));
    }

    @AfterThrowing(
            pointcut = "com.spring.aop.springAOP.exampleAOP.aspects.CommonPointcutConfiguration.businessPackageCommonConfig()",
            throwing = "exception")
    public void logMethodCallAfterException(JoinPoint joinPoint, Exception exception){
        logger.info("AfterThrowing Aspect - Method called is - {} throw an exception - {} ", joinPoint, exception.getMessage());
    }

    @After("com.spring.aop.springAOP.exampleAOP.aspects.CommonPointcutConfiguration.allCommonConfigUsingBean()")
    public void logMethodCallAfter(JoinPoint joinPoint){
        logger.info("After Aspect - Method called is - {} executed successfully",joinPoint);
    }

    @AfterReturning(
            pointcut = "com.spring.aop.springAOP.exampleAOP.aspects.CommonPointcutConfiguration.dataPackageCommonConfig()",
            returning = "resultValue")
    public void logMethodCallAfterSuccessfulExecution(JoinPoint joinPoint, Object resultValue){
        logger.info("AfterReturning Aspect - Method called is - {} returns - {} ", joinPoint, resultValue);
    }
}
