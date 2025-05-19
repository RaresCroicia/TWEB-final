package com.mobylab.springbackend.dto.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Value;

import java.util.UUID;

public class LoginResponseDto {
    @JsonProperty("access_token")
    private String token;
    
    @JsonProperty("token_type")
    private String type = "Bearer";
    
    @JsonProperty("expires_in")
    @Value("${token.ttl}")
    private long expire;

    @JsonProperty("user_id")
    private UUID userId;

    public LoginResponseDto(String token, UUID userId) {
        this.token = token;
        this.userId = userId;
    }

    public String getToken() {
        return token;
    }

    public LoginResponseDto setToken(String token) {
        this.token = token;
        return this;
    }

    public String getType() {
        return type;
    }

    public LoginResponseDto setType(String type) {
        this.type = type;
        return this;
    }

    public long getExpire() {
        return expire;
    }

    public LoginResponseDto setExpire(long expire) {
        this.expire = expire;
        return this;
    }
} 