package com.example.apiQuotaProject.repository;

import com.example.apiQuotaProject.model.ApiKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ApiKeyRepository extends JpaRepository<Integer , Long> {

    Optional<ApiKey> findByApiKey(String apiKey);


}
