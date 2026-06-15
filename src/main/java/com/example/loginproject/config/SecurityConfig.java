package com.example.loginproject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests((requests) -> requests
                .requestMatchers("/login", "/api/**").permitAll()
                .anyRequest().authenticated() // Saare pages ke liye login zaroori hai
                )
                .formLogin((form) -> form
                .loginPage("/login") // Hamara custom login page url
                .defaultSuccessUrl("/", true) // Login hone ke baad index page par bhejega
                .permitAll()
                )
                .logout((logout) -> logout.permitAll());

        return http.build();
    }

    // Testing ke liye login credentials (Username & Password)
    @Bean
    public UserDetailsService userDetailsService() {
        @SuppressWarnings("deprecation")
        UserDetails user = User.withDefaultPasswordEncoder()
                .username("admin") // Aapka username
                .password("password123") // Aapka password
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(user);
    }
}
