package com.blake.malllite.interceptor;

import com.blake.malllite.common.UserHolder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
@Slf4j
@Component
public class LogInterceptor implements HandlerInterceptor {
    private static final String START_TIME = "startTime";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        //记录请求开始时间
        request.setAttribute(START_TIME, System.currentTimeMillis());
        log.info("请求开始:{},{}", request.getMethod(), request.getRequestURI());
        return true;

    }
    //计算请求耗时
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        Long start = (Long) request.getAttribute(START_TIME);
        long cost = System.currentTimeMillis() - start;
        Long userId = (Long) request.getAttribute("USER_ID");
        log.info("请求结束:url={},userId={},status={},耗时={}ms",
                request.getRequestURI(), userId, response.getStatus(), cost);
        if (ex != null) {

            log.error(
                    "接口异常:",
                    ex
            );

        }

    }
}