package com.example.loginsystem.auth;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TokenService {

    private final Map<String, String> tokenStore = new ConcurrentHashMap<>();

    public String createToken(String username) {
        String token = UUID.randomUUID().toString().replace("-", "");
        tokenStore.put(token, username);
        return token;
    }

    public Optional<String> getUsernameByToken(String token) {
        if (token == null || token.isBlank()) {
            return Optional.empty();
        }
        return Optional.ofNullable(tokenStore.get(token));
    }

    public void removeToken(String token) {
        if (token != null) {
            tokenStore.remove(token);
        }
    }

    public static String extractBearerToken(String authorization) {
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            return null;
        }
        return authorization.substring(7).trim();
    }
}
