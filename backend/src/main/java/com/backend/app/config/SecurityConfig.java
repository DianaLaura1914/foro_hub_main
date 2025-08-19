package com.backend.app.config;
/*
import org.springframework.boot.autoconfigure.integration.IntegrationProperties.Management;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
 
 @Bean
 SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
  return http.authorizeHttpRequests()
    .requestMatchers(HttpMethod.GET,"/BasRecursosEventos/ConsultaRecursosEventos").permitAll()
    .anyRequest().authenticated()
    .and()
    .csrf(config -> config.disable())
    .sessionManagement(Management -> Management.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
    .build();
   
 }

}*/