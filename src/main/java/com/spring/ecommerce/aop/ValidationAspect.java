/*
package com.spring.ecommerce.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class ValidationAspect {

    // Just implemented for practice, hence commenting

    Logger LOGGER = LoggerFactory.getLogger(ValidationAspect.class);

    @Around(value = "execution(* com.spring.ecommerce.service.ProductService.getProductById(..)) && args(id)")
    public Object validate(ProceedingJoinPoint joinPoint, int id) {
        if(id < 1){
            LOGGER.error("Invalid Product Id");
            return ResponseEntity.badRequest().body("Invalid Product Id");
        }
        else{
            try {
                return joinPoint.proceed();
            } catch (Throwable throwable) {
                LOGGER.error("Error Occurred", throwable);
            }
        }
        return null;
    }
}
*/
