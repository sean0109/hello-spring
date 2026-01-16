package hello.hello_spring.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component    // 이런식으로 빈을 등록해 주거나, SpringConfig에 수동으로 빈을 등록해 준다.
public class TimeTraceAop {

    //@Around("execution(* hello.hello_spring.service..*(..))")   // 서비스 하위에 적용하라
    @Around("execution(* hello.hello_spring..*(..))")   // package 하위에 다 적용하라
    public Object execute(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();
        System.out.println("START :  "+ joinPoint.toString());  // 어떤 메서드인지 출력 가능

        try{
            // joinPoint.proceed() -> 다음 메서드로 진행
            return joinPoint.proceed();

        }finally{
            long finish = System.currentTimeMillis();
            long timeMs = finish - start;
            System.out.println("END : " + joinPoint.toString() +" " + timeMs + " ms");
        }
    }
}
