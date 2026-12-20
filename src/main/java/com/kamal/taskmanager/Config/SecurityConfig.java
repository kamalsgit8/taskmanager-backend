package com.kamal.taskmanager.Config;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
        return http.build();


    }

}


//
//@Configuration	Tells Spring this class defines settings and objects it should create at startup.
//@Bean PasswordEncoder	Spring creates one BCryptPasswordEncoder that any class can have injected, using dependency injection like your repositories.
//BCrypt	It hashes passwords one-way with a random salt, so even if the database leaks, the real passwords can't be read.
//csrf.disable()	CSRF protection is for cookie-based sessions, and our API will use tokens instead, so it would only block Postman and React requests.
//anyRequest().permitAll()	A temporary setting so your existing endpoints keep working while we build login. We lock it down in 7d and 7e.
//SecurityFilterChain	The list of security rules every request passes through before it reaches a controller.