package com.example.apiQuotaProject.service;

import com.example.apiQuotaProject.repository.ApiKeyRepository;
import com.example.apiQuotaProject.model.ApiKey;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;


import java.util.concurrent.TimeUnit;

import static java.util.concurrent.TimeUnit.HOURS;


@Service
public class QuotaService {
    private final ApiKeyRepository apiKeyRepository;
    //below one is StringRedisTemplate
//    private final StringRedisTemplate redisTemplate;
    //and this one is generic RedisTemplate
    private final RedisTemplate<String, Object> redisTemplate;

    //constructor
    public QuotaService(ApiKeyRepository apiKeyRepository,RedisTemplate redisTemplate) {
            this.apiKeyRepository =apiKeyRepository;
            this.redisTemplate = redisTemplate;
    }

        public ApiKey getKeyDetails(String apiKey){
            return apiKeyRepository.findByApiKey(apiKey).orElse(null);
        }

        public boolean checkQuota(String apiKey){
            ApiKey config = apiKeyRepository.findByApiKey(apiKey).orElse(null);
            if ( config == null) {
                return false;
            }

            String redisKey = "quota:usage:"+apiKey;
            //new added
            Long newCount = redisTemplate.opsForValue().increment(redisKey);
            System.out.println("count="+newCount);
            System.out.println("limit="+config.getRequestLimit());
            if(newCount ==1){
                redisTemplate.expire(redisKey,24, HOURS);
            }
            if(newCount> config.getRequestLimit()){
                return false;
            }
            //below old one 
//            String currentUsage = (String)redisTemplate.opsForValue().get(redisKey);
//            int count = (currentUsage== null) ? 0 : Integer.parseInt(currentUsage);
//            if (count<config.getRequestLimit()){
//                redisTemplate.opsForValue().increment(redisKey);
//                if(count==0){
//                    redisTemplate.expire(redisKey,24, HOURS);
//                }
//                return true;
//            }
            return true;
        }
    }

