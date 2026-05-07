package org.example.loggin;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.example.Service.UserService;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class logging
{
    @Before("execution(public void org.example.Service.UserService.logIn())")
    public void loggingAdvice1() {
        System.out.println("Begin loggingAdvice1");
    }

    @After("execution(public void org.example.Service.UserService.logIn())")
    public void loggingAdive(){
        System.out.println("Running after logIn");
    }
}
