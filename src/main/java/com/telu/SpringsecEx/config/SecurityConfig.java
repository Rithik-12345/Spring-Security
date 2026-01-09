package com.telu.SpringsecEx.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(customizer -> customizer.disable());
        http.authorizeHttpRequests(request -> request.anyRequest().authenticated());

        //http.formLogin(Customizer.withDefaults());
        http.httpBasic(Customizer.withDefaults()); // This is for the Rest Access. Like for getting the expected output in the Postman.
        http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); // This is like we have to send the request everytime when we run in the browser like it will ask for login form all the time. But it will work normally for the Postman(Like RestAPI).
        return http.build();
    }
}
