package com.winter.minor;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PrintExecutionTimeAspect {

	@Around("@annotation(com.winter.annotation.PrintExecutionTime)")
	public Object printExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
		long start = System.currentTimeMillis();
		Object object = joinPoint.proceed();
		long executionTime = System.currentTimeMillis() - start;

		System.out.println("executed " + joinPoint.toShortString() + " with " + joinPoint.getArgs().length + " args in "
				+ executionTime + " ms.");
		return object;
	}

	@Before("@annotation(com.winter.annotation.PrintExecutionTime)")
	public void beforePrintExecutionTime(JoinPoint joinPoint) {
		System.out.println("before " + joinPoint.toShortString() + " with " + joinPoint.getArgs().length + " args.");
	}

	@After("@annotation(com.winter.annotation.PrintExecutionTime)")
	public void afterPrintExecutionTime(JoinPoint joinPoint) {
		System.out.println("after " + joinPoint.toShortString() + " with " + joinPoint.getArgs().length + " args.");
	}

	@AfterReturning(pointcut = "@annotation(com.winter.annotation.PrintExecutionTime)", returning = "result")
	public void afterReturningPrintExecutionTime(JoinPoint joinPoint, Object result) {
		String resultStr = (result != null) ? result.toString() : "null";
		System.out.println("afterReturning " + joinPoint.toShortString() + " with " + joinPoint.getArgs().length
				+ " args returning " + resultStr);
	}

	@AfterThrowing(pointcut = "@annotation(com.winter.annotation.PrintExecutionTime)", throwing = "ex")
	public void afterThrowingPrintExecutionTime(JoinPoint joinPoint, Exception ex) {
		System.out.println("afterThrowing " + joinPoint.toShortString() + " with " + joinPoint.getArgs().length
				+ " args throwing " + ex.toString());
	}
}