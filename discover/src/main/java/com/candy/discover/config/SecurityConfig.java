package com.candy.discover.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/festivals")
                .permitAll()

                .requestMatchers("/h2-console/**")
                .permitAll()

                .requestMatchers("/api/festivals/{id}/match")
                .authenticated()

                .anyRequest()
                .authenticated()
        ).oauth2Login(oauth2 -> oauth2.defaultSuccessUrl("/api/festivals"))
                .headers(headers -> headers.frameOptions(frame -> frame.disable()))
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/h2-console/**")
                )
        ;

        return http.build();
    }
}
