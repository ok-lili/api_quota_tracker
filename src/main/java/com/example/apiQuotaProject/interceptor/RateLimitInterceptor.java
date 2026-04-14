package com.example.apiQuotaProject.interceptor;

import com.example.apiQuotaProject.service.QuotaService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component

public class RateLimitInterceptor implements HandlerInterceptor {
    private final QuotaService quotaService;
    @Autowired
    public RateLimitInterceptor(QuotaService quotaService){
        this.quotaService= quotaService;
    }
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception{
        System.out.println("INTERCEPTOR HIT");
        String apiKey = request.getHeader("x-api-key");
        if(apiKey==null || apiKey.isEmpty()){
            response.setStatus(401);
            response.getWriter().write("API IS MISSING");

            return false;
        }
        boolean allowed = quotaService.checkQuota(apiKey);
        if(!allowed){
            response.setStatus(429); //many request
            response.getWriter().write("DAILY LIMIT EXCEEDED");
            System.out.println("blocked");
            return false;
        }
        return true; // sbb shi to controller pss

    }


}
