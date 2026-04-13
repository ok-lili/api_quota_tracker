package com.example.apiQuotaProject.service;

import com.example.apiQuotaProject.repository.ApiKeyRepository;
import com.example.apiQuotaProject.model.ApiKey;
import org.hibernate.grammars.hql.HqlParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;


import static java.util.concurrent.TimeUnit.HOURS;


@Service
public class QuotaService(ApiKeyRepository apiKeyRepository,StringRedisTemplate redisTemplate) {
    private final ApiKeyRepository apiKeyRepository;
    private final StringRedisTemplate redisTemplate;
    public QuotaService(ApiKeyRepository apiKeyRepository){
        this.apiKeyRepository = apiKeyRepository;
        this.redisTemplate = redisTemplate;
    }
    public ApiKey getKeyDetails(String apiKey){
        return apiKeyRepository.findByApiKey(apiKey);
    }

    public boolean checkQuota(String apiKey){
       ApiKey config = apiKeyRepository.findByApiKey(apiKey);
       if ( config == null) {
           return false;
       }

       String redisKey = "quota:usage:"+apiKey;
       String currentUsage = redisTemplate.opsForValue.get(redisKey);
       int count = (currentUsage== null) ? 0 : Integer.parseInt(currentUsage);
       if (count<config.getDailylimit()){
           redisTemplate.opsForValue().increment(redisKey);
           if(count==0){
               redisTemplate.expire(redisKey,24, HOURS);
           }
           return true;
       }

    return false;
    }
}
