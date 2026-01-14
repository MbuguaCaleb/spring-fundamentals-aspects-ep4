**Aspect Oriented Programming**

```
Inversion of control is a phenomenon where an application is controlled by Spring rather than
Classes  you write.

Spring controls the classes accoding to how you have defined and used the annotations.

Aspects deal with more of the step execution of our CODE

A Transactional for example is an aspect.

Aspects help decouble business logic code, and the boiler plate code

Aspects help us intercept specific methods

Important concepts when it comes to aspects:

(a)PointCut, JoinPoint, Aspect. Kind of Join Points,

```

**Aspects**

```
A new aspect must be annotated with @Aspect

@Aspect
public class HelloServiceAspect {
}

An Aspect is a decoupled piece of code that intercepts a specific group of methods
You have to define the methods that need to be intercepted somehow,

An aspect can run, before/ after the method or when an exception has been thrown etc.
When we use aspects they must be enabled.

@Configuration
@ComponentScan(basePackages = "services")
@EnableAspectJAutoProxy
public class ProjectConfig {
    
}

For an aspect to take effect, there must be an instance of the aspect in Spring Context.

@Aspect annotation to be noted is not a StereoType annotation.

This means that by declaring @Aspect, we shall not create an instance of it in the token
as in other Sterotype annotations.

If do not add the aspect into the context Spring will not execute its functionality.

Inside the aspect I define the logic that i want to decouple from my normal business code

simple @Before aspect in action,

@Before("execution(* services.HelloService.hello(..)) ")
public void before(){
    System.out.println("A");
}

Before the Hello method in the Hello Service, we will always Print "A"
The below are called join points,

@After(), @Before(), @AfterReturning(), @AfterThrowing()

Aspects enhance complete code decoupling from the methods they intercept.

we use aspects to add functionality/decorate our methods,
Not to replace functionality of our methods.

Aspects decouple what should happen together with the method.

Rule of the thumb, is decorating the functionality with something else, rather than replacing
the functionality with something else.

It is best when aspects run or are weaved at runtime.

```

**Functionalities that are awesome for aspects include**

```
(a)Logging

when we do logging we may not want to see logging together with our business code
we want it to happen but we dont want to see it with our methods


```
**Notes By**

```
MbuguaCaleb

```