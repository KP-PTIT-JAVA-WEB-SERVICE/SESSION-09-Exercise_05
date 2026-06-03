package com.re.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
@Slf4j
public class SystemFailureMonitorAspect {

    @AfterThrowing(
            pointcut = "execution(* com.re.service.OrderService.*(..))",
            throwing = "exception"
    )
    public void logSystemError(JoinPoint joinPoint, Throwable exception){
        try {
            String requestId = UUID.randomUUID().toString();
            MDC.put("requestId", requestId);

            String methodName = joinPoint.getSignature().toShortString();
            log.error("Trạm gác lỗi phát hiện sự cố tại phương thức [{}]. Chi tiết: ", methodName, exception);
        }
        finally {
            MDC.clear();
        }
    }
}
