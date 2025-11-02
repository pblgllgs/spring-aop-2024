package com.pblgllgs.sb3aop.user;
/*
 *
 * @author pblgl
 * Created on 01-05-2024
 *
 */

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect
@Component
public class MethodExecutionAspect {
    private final Logger logger = Logger.getLogger(getClass().getName());

    @Before("execution(* UserController.*(..))")
    public void beforeUserControllerMethodExecution(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("Before executing UserController method: " + methodName);
    }

    @After("execution(* UserController.*(..))")
    public void afterUserControllerMethodExecution(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("After executing UserController method: " + methodName);
    }

    @Before("execution(* MessageController.*(..))")
    public void beforeMessageControllerMethodExecution(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("Before executing MessageController method: " + methodName);
    }
}
