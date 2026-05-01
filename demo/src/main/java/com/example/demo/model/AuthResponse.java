package com.example.demo.model;

public class AuthResponse {
    // Corresponde ao campo 'token' na UML
    private String token; 
    
    // Corresponde ao campo 'username' na UML (útil para confirmação)
    private String username;

    // Construtor padrão (necessário para serialização JSON)
    public AuthResponse() {
    }

    // Construtor com todos os campos
    public AuthResponse(String token, String username) {
        this.token = token;
        this.username = username;
    }

    // --- Getters e Setters ---

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}