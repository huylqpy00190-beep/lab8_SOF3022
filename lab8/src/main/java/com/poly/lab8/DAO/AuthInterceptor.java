package com.poly.lab8.DAO;

import com.poly.lab8.entity.Account;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    @Autowired
    HttpSession session;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        Account user = (Account) session.getAttribute("user");

        String error = "";
        if (user == null) {
            error = "Please login!";
        } else if (!user.isAdmin() && uri.startsWith("/admin")) {
            error = "Access denied! Admin role required.";
        }

        if (error.length() > 0) {
            // Lưu lại URI đang truy cập để sau khi login xong quay lại đúng trang này
            session.setAttribute("securityUri", uri);
            // Chuyển hướng kèm thông báo lỗi
            response.sendRedirect("/auth/login?message=" + error);
            return false;
        }
        return true;
    }
}