package com.customerplatform.ai_support_platform.config;


import com.customerplatform.ai_support_platform.auth.jwt.JwtAuthFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthFilter jwtAuthFilter) throws  Exception{

        http
                .cors(cors->{})
                .csrf(csrf->csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/health/**",
                                "/nlp/**",
                                "/auth/login",
                                "/auth/signup",
                                "/tickets/alerts/**",
                                "/tickets/*/alert-sent"
                        )
                        .permitAll()
                        .anyRequest().authenticated())

                .addFilterBefore(
                        jwtAuthFilter ,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

}
