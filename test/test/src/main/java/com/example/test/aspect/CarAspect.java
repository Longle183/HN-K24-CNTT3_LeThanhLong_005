package com.example.test.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class CarAspect {

    @Before("execution(* com.example.test2.service.CarService.createCar(..)) || execution(* com.example.test2.service.CarService.updateCar(..)) || execution(* com.example.test2.service.CarService.patchCar(..))")
    public void logMethodName(JoinPoint joinPoint) {
        log.info("Method Name: {}", joinPoint.getSignature().getName());
    }
}
