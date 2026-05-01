package com.example.demo.util;

// 1. Spring e Segurança
import org.springframework.beans.factory.annotation.Value; // Para injetar a chave secreta
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

// 2. JJWT Core
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders; // Necessário para a conversão Base64 (se usado)
import io.jsonwebtoken.security.Keys; // Necessário para criar a SecretKey
import javax.crypto.SecretKey; // A nova classe de chave de criptografia

// 3. Java Utilities
import java.util.Date;
import java.util.function.Function;

@Component
public class JwtTokenUtil {

    private SecretKey key; // Nova forma de armazenar a chave

    private static final long JWT_TOKEN_VALIDITY = 5 * 60 * 60; // 5 horas

    // Construtor usado para injetar a string secreta e criar a SecretKey
    public JwtTokenUtil(@Value("${jwt.secret}") String secret) {
        // Assume que a chave é uma string Base64.
        // Se for uma string simples, use: Keys.hmacShaKeyFor(secret.getBytes());
        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret)); 
    }

    public String getUsernameFromToken(String token) {
        return getClaimFromToken(token, Claims::getSubject);
    }

    public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaimsFromToken(token);
        return claimsResolver.apply(claims);
    }

    // Método Corrigido para Parsing
    private Claims getAllClaimsFromToken(String token) {
        return Jwts.parser()
                .verifyWith(this.key) // Usa a chave SecretKey para verificação
                .build()
                .parseSignedClaims(token) // Método moderno para obter as claims
                .getPayload();
    }

    // Método Corrigido para Geração de Token
    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                .subject(userDetails.getUsername()) // Uso do método 'subject' (também aceita setSubject)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY * 1000))
                .signWith(this.key, Jwts.SIG.HS512) // Usa a chave SecretKey e a constante Jwts.SIG
                .compact();
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = getUsernameFromToken(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    private Boolean isTokenExpired(String token) {
        final Date expiration = getClaimFromToken(token, Claims::getExpiration);
        return expiration.before(new Date());
    }
}