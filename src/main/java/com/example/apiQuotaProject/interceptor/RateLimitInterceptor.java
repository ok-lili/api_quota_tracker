package com.example.apiQuotaProject.interceptor;

import com.example.apiQuotaProject.service.QuotaService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {
    @Autowired
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception{
        String apiKey = request.getHeader("x-api-key");
        if(apiKey==null || apiKey.isEmpty()){
            response.setStatus(401);
            response.getWriter().write("API IS MISSING");
            return false;
        }
        boolean allowed = QuotaService.checkQuota(apiKey);
        if(!allowed){
            response.setStatus(429); //many request
            response.getWriter().write("DAILY LIMIT EXCEEDED");
            System.out.println("blocked");
            return false;
        }
        return true; // sbb shi to controller pss
    }


}
