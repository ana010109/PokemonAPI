package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // Habilita o uso de @PreAuthorize nos Controllers
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    /**
     * Define o codificador de senha (BCrypt) a ser usado. ESSENCIAL.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Configuração de Usuários em Memória. Substitui o CustomUserDetailsService.
     * Os usuários e senhas são definidos aqui.
     * As senhas são codificadas usando o PasswordEncoder.
     */
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        
        UserDetails user = User.builder()
            .username("ash")
            // Codifica a senha 'senha123'
            .password(passwordEncoder.encode("senha123")) 
            .roles("USER")
            .build();

        UserDetails admin = User.builder()
            .username("cynthia")
            // Codifica a senha 'admin123'
            .password(passwordEncoder.encode("admin123"))
            .roles("ADMIN", "USER")
            .build();

        // Gerencia os usuários em memória
        return new InMemoryUserDetailsManager(user, admin);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 1. Desabilita CSRF (Comum em APIs REST)
            .csrf(csrf -> csrf.disable())
            
            // 2. Define regras de autorização
            .authorizeHttpRequests(auth -> auth
                // Permite acesso público ao endpoint de login
                .requestMatchers("/api/auth/**", "/api/treinadores").permitAll()
                // Requer autenticação para todos os outros endpoints
                .anyRequest().authenticated()
            )
            
            // 3. Define política de sessão como stateless (sem estado) para JWT
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            );

        // 4. Adiciona o filtro JWT para validar o token em cada requisição
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}