package com.example.session7_ex2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private String currentUserRole = "VIP";

    @Before("execution(* com.example.session7_ex2.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {
        if (!"ADMIN".equals(currentUserRole)) {
            throw new RuntimeException(
                    "TRUY CAP BI TU CHOI: User role '" + currentUserRole + "' khong duoc phep goi "
                            + joinPoint.getSignature().toShortString());
        }
    }
}
