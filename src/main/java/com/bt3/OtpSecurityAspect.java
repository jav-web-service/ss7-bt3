package com.bt3;

package com.example.fintech.aspect;

import com.example.fintech.security.RequiresOTP;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {

    @Around("@annotation(requiresOTP)")
    public Object checkOtp(ProceedingJoinPoint joinPoint, RequiresOTP requiresOTP) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String otp = null;

        // Tìm tham số OTP trong danh sách args
        for (Object arg : args) {
            if (arg instanceof String) {
                otp = (String) arg;
                break;
            }
        }

        // Bẫy dữ liệu: OTP null hoặc rỗng
        if (otp == null || otp.trim().isEmpty()) {
            throw new RuntimeException("Giao dịch thất bại: OTP không được để trống");
        }

        // Giả lập verify OTP
        if (!verifyOtp(otp)) {
            throw new RuntimeException("Giao dịch thất bại: Sai OTP");
        }

        return joinPoint.proceed();
    }

    private boolean verifyOtp(String otp) {
        // Giả lập OTP hợp lệ là "123456"
        return "123456".equals(otp);
    }
}
