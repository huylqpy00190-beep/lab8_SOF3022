package com.poly.lab8.Config;

import com.poly.lab8.DAO.AuthInterceptor;
import com.poly.lab8.DAO.LogInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer {
    @Autowired AuthInterceptor authInterceptor;
    @Autowired
    LogInterceptor logInterceptor; // Tiêm LogInterceptor vào

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Interceptor bảo mật
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/admin/**", "/account/**", "/order/**")
                .excludePathPatterns("/admin/home/index");

        // Interceptor ghi log (áp dụng cho tất cả hoặc các trang bảo mật)
        registry.addInterceptor(logInterceptor)
                .addPathPatterns("/admin/**", "/account/**", "/order/**");
    }
}
