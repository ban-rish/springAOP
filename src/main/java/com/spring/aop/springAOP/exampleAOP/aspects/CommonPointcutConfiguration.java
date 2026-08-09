package com.spring.aop.springAOP.exampleAOP.aspects;

import org.aspectj.lang.annotation.Pointcut;

public class CommonPointcutConfiguration {

    @Pointcut("execution(* com.spring.aop.springAOP.exampleAOP.*.*.*(..))")
    public void businessAndDataPackageCommonConfig(){}

    @Pointcut("execution(* com.spring.aop.springAOP.exampleAOP.business.*.*(..))")
    public void businessPackageCommonConfig(){}

    @Pointcut("execution(* com.spring.aop.springAOP.exampleAOP.data.*.*(..))")
    public void dataPackageCommonConfig(){}

    @Pointcut("bean(*Service*)")
    public void allCommonConfigUsingBean(){}

    @Pointcut("@annotation(com.spring.aop.springAOP.exampleAOP.annotations.TrackTime)")
    public void trackTimeAnnotation(){}
}
