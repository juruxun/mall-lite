package com.blake.malllite.config;

import com.blake.malllite.interceptor.JwtInterceptor;
import com.blake.malllite.interceptor.LogInterceptor;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private JwtInterceptor jwtInterceptor;
    @Resource
    private LogInterceptor logInterceptor;
    @Override
    public void addInterceptors(InterceptorRegistry registry){
        //注册日志拦截器
        registry.addInterceptor(logInterceptor)
                .addPathPatterns("/**");
        //注册JWT拦截器
        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/user/login",
                        "/product/list",
                        "/product/**",
                        "/product",
                        "/Order/*",
                        "/admin/dashboard","/doc.html",
                        "/webjars/**",
                        "/v3/api-docs/**",
                        "/swagger-ui/**",
                        "/swagger-ui.html")
                ;
    }


}
