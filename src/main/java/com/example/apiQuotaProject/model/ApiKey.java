package com.example.apiQuotaProject.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "api_keys")
@AllArgsConstructor
@NoArgsConstructor
public class ApiKey {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name="apikey")
    private String apiKey;
    @Column(name="plan")
    private String plan;
    @Column(name="requestlimit")
    private int requestLimit;
    @Column(name="username")
    private String username;

}
