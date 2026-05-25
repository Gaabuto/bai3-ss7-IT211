package com.example.bai3.aspect;

import com.example.bai3.annotation.RequiresOTP;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OTPAspect {

    @Around("@annotation(requiresOTP)")
    public Object verifyOTP(
            ProceedingJoinPoint joinPoint,
            RequiresOTP requiresOTP
    ) throws Throwable {

        Object[] args = joinPoint.getArgs();

        String otp = null;

        for (Object arg : args) {
            if (arg instanceof String) {
                otp = (String) arg;
            }
        }

        // bẫy dữ liệu OTP rỗng
        if (otp == null || otp.trim().isEmpty()) {
            return "OTP không được để trống";
        }

        // kiểm tra OTP
        if (!verifyOtp(otp)) {
            return "Sai OTP";
        }

        return joinPoint.proceed();
    }

    private boolean verifyOtp(String otp) {
        return otp.equals("123456");
    }
}