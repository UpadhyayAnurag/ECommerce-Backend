package com.spring.ecommerce.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerformanceMonitoringAspect {

    Logger LOGGER = LoggerFactory.getLogger(PerformanceMonitoringAspect.class);

    @Around(value = "execution(* com.spring.ecommerce.service.*.*(..))")
    public Object monitorExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        Object obj = null;
        long startTime = System.currentTimeMillis();
        obj = joinPoint.proceed();
        long endTime = System.currentTimeMillis();
        LOGGER.info("Method {} executed in {} ms", joinPoint.getSignature().getName(), endTime - startTime);
        return obj;
    }
}
