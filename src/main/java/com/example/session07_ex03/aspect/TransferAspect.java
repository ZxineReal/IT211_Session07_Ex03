package com.example.session07_ex03.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class TransferAspect {
    private boolean verifyOtp(String otp) {
        return otp != null && otp.equals("123456");
    }

    @Around("@annotation(com.example.session07_ex03.annotation.RequiresOTP)")
    public Object checkOtpBeforeTransaction(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        String otpValue = extractOtpFromArgs(args);
        if (otpValue == null || otpValue.trim().isEmpty()) {
            return String.format("Giao dịch %s thất bại: Vui lòng nhập mã OTP", methodName);
        }
        if (!verifyOtp(otpValue)) {
            return String.format("Giao dịch %s thất bại: Mã OTP không chính xác", methodName);
        }
        return joinPoint.proceed();
    }

    private String extractOtpFromArgs(Object[] args) {
        if (args == null || args.length == 0) {
            return null;
        }
        Object lastArg = args[args.length - 1];
        if (lastArg instanceof String) {
            return (String) lastArg;
        }
        return null;
    }
}