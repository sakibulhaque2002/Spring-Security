package com.example.securitydemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.http.SessionCreationPolicy;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails sakib = User.withUsername("sakib")
                .password(passwordEncoder.encode("sakib"))
                .roles("ADMIN") // Full access
                .build();

        UserDetails akib = User.withUsername("akib")
                .password(passwordEncoder.encode("akib"))
                .roles("MANAGER") // Profile + Orders + Reports
                .build();

        UserDetails rakib = User.withUsername("rakib")
                .password(passwordEncoder.encode("rakib"))
                .roles("USER_ADVANCED") // Profile + Orders
                .build();

        UserDetails nagib = User.withUsername("nagib")
                .password(passwordEncoder.encode("nagib"))
                .roles("USER_BASIC") // Profile only
                .build();

        return new InMemoryUserDetailsManager(sakib, akib, rakib, nagib);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/public/**").permitAll()
                        .requestMatchers("/api/profile").hasAnyRole("USER_BASIC","USER_ADVANCED","MANAGER","ADMIN")
                        .requestMatchers("/api/orders").hasAnyRole("USER_ADVANCED","MANAGER","ADMIN")
                        .requestMatchers("/api/reports").hasAnyRole("MANAGER","ADMIN")
                        .requestMatchers("/api/admin").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
