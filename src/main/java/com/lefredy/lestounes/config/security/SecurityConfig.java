package com.lefredy.lestounes.config.security;

import com.lefredy.lestounes.filters.JwtFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

        @Autowired
        private JwtFilter jwtFilter;

        @Bean
        SecurityFilterChain securityFilterChain(HttpSecurity http)
                        throws Exception {

                return http
                                .authorizeHttpRequests(auth -> auth
                                                .requestMatchers("/api/v*/users/auth/public/**", "/v3/api-docs/**",
                                                                "/swagger-ui/**", "/swagger-ui.html")
                                                .permitAll()
                                                .requestMatchers("/api/v*/admin/**",
                                                                "/api/v*/library/playlist/admin/**",
                                                                "/api/v*/users/auth/grant/**",
                                                                "/api/v*/metrics/dashboard/admin/**")
                                                .hasAuthority("ADMIN")
                                                .requestMatchers(HttpMethod.GET, "/api/v*/users", "/api/v*/users/{id}",
                                                                "/api/v*/metrics/PlaySession",
                                                                "/api/v*/metrics/PlaySession/{id}")
                                                .hasAuthority("ADMIN")
                                                .requestMatchers(HttpMethod.PATCH, "/api/v*/metrics/PlaySession/{id}",
                                                                "/api/v*/library/track/{id}")
                                                .hasAuthority("ADMIN")
                                                .requestMatchers(HttpMethod.DELETE, "/api/v*/metrics/PlaySession/{id}",
                                                                "/api/v*/library/track/{id}")
                                                .hasAuthority("ADMIN")
                                                .requestMatchers(HttpMethod.POST, "/api/v*/library/track")
                                                .hasAuthority("ADMIN")
                                                .anyRequest().authenticated())
                                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                                .cors(AbstractHttpConfigurer::disable) // enable in prod
                                .csrf(AbstractHttpConfigurer::disable) // enable in prod & handle
                                .build();
        }

}