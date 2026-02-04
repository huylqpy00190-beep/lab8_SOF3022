package com.poly.lab8.DAO;

import com.poly.lab8.entity.Account;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LogInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        Account user = (Account) request.getSession().getAttribute("user");
        String username = (user != null) ? user.getFullname() : "Guest";

        // In ra Console (Hoặc ghi vào File/Database nếu cần)
        System.out.println("LOG INFO:");
        System.out.println(">> URI: " + request.getRequestURI());
        System.out.println(">> Time: " + new java.util.Date());
        System.out.println(">> User: " + username);
        System.out.println("-----------------------------------");

        return true;
    }
}
