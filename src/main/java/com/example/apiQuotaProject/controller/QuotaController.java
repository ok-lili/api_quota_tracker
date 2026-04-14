package com.example.apiQuotaProject.controller;

import com.example.apiQuotaProject.model.ApiKey;
import com.example.apiQuotaProject.service.QuotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/keys")
public class QuotaController {
    @Autowired
    private QuotaService quotaService;
    @GetMapping("/{keyValue}")
    public ResponseEntity<ApiKey> getApiKeyDetails(@PathVariable String keyValue){
        ApiKey keyDetails = quotaService.getKeyDetails(keyValue);
         if (keyDetails==null){
             return ResponseEntity.notFound().build();
         }
         return ResponseEntity.ok(keyDetails);
    }
    @GetMapping("/test")
    public String test() {
        return "API is working!";
    }
}
