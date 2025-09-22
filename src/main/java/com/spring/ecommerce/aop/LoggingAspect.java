package com.spring.ecommerce.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    @Before(value = "execution(* com.spring.ecommerce.service.OrderService.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        LOGGER.info("Logging Before " + joinPoint.getSignature().getName()+" Method Execution");
    }

    @After(value = "execution(* com.spring.ecommerce.service.OrderService.*(..))")
    public void logAfter(JoinPoint joinPoint) {
        LOGGER.info("Logging After " + joinPoint.getSignature().getName() + " Method Execution");
    }
}
