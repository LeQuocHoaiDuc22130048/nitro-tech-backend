package com.nitrotech.api.domain.auth.usecase;

public interface TokenProvider {
    String generate(String subject);
    String generateWithRoles(String subject, java.util.List<String> roles);
    String extractSubject(String token);
    java.util.List<String> extractRoles(String token);
    boolean isValid(String token);
    java.util.Date getExpiration(String token);
}
