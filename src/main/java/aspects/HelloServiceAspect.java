package aspects;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class HelloServiceAspect {

    /*
    //inside the aspect I define the logic that i want to decouple from my normal business code
    //inside the before we specify the names of the methods we want to intercept
    //.. the two dots are incase there is any overriding
    @Before("execution(* services.HelloService.hello(..)) ")
    public void before(){
        System.out.println("A");
    }

    //After is executed no matter or not if you have an exception
    @After("execution(* services.HelloService.hello(..)) ")
    public void after(){
        System.out.println("B");
    }

    //It is run incase th execution of the method ended without an exception.
    //AfterReturning will never be executed if an exception is thrown by your method
    @AfterReturning("execution(* services.HelloService.hello(..)) ")
    public void afterReturning(){
        System.out.println("C");
    }


    //Executed Only after the method throws an exception
    @AfterThrowing("execution(* services.HelloService.hello(..)) ")
    public void afterThrowing(){
        System.out.println("D");
    }
    */

    /*
    //the ProceedingJoint point when i am using around represents the intercepted method
    //i can choose to completely ignore the results of the intercepted method
    //the around is very powerful and comptletely overrides the functioning of my method.
    @Around("execution(* services.HelloService.hello(..)) ")
    public Object around(ProceedingJoinPoint joinPoint){
        //the method when i am using the join point is represented by
        System.out.println("Something Else!!!!");
        return "Something else! ";
    }
    */


    //with the around we are able to do something before and after the execution of our method
    //this is a very powerful interception of my methods
    //at the end of the around method i am able to give my method a new return
    //because the around is very powerful, we should always remember that we use aspects as decorators,
    //rather than replacers of the Logic

    @Around("execution(* services.HelloService.hello(..)) ")
    public Object around(ProceedingJoinPoint joinPoint) {
        System.out.println("A");
        Object result = null;
        try {
            result = joinPoint.proceed();
            System.out.println("B");
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return result;
    }


}
