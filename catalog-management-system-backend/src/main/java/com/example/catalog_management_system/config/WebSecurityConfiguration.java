package com.example.catalog_management_system.config;

import com.example.catalog_management_system.filters.JwtRequestFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static org.apache.catalina.webresources.TomcatURLStreamHandlerFactory.disable;



@Configuration
@EnableWebSecurity
public class WebSecurityConfiguration {

    private final JwtRequestFilter authFilter;


    public WebSecurityConfiguration(JwtRequestFilter authFilter) {
        this.authFilter = authFilter;
    }
        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
            return http
                    .csrf(AbstractHttpConfigurer::disable)  // Disable CSRF
                    .authorizeHttpRequests(request -> request
                            .requestMatchers("/authentication", "/signup","/api/user/category","/api/user/product","/api/user/products","api/admin/category","api/admin/catalog","/api/admin/catalogs","/api/user/catalog/search/**","/api/user/catalogs","/api/admin/{productId}",
                                    "/api/admin/products","/api/admin/categories","/api/admin/product","/api/admin/search/**","/api/admin/product/**","/api/user/search/**","api/admin/search/catalog/**","/api/admin/catalog/**","api/admin/catalog/{catalogId}/products")  // Public endpoints
                            .permitAll()
                            .requestMatchers("/api/**")  // Secure API endpoints
                            .authenticated()
                    )
                    .sessionManagement(session -> session
                            .sessionCreationPolicy(SessionCreationPolicy.STATELESS)  // Stateless session management
                    )
                    .addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class)  // Add custom filter
                    .build();
        }
        @Bean
        public PasswordEncoder passwordEncoder(){
            return new BCryptPasswordEncoder();
        }
        @Bean
                public AuthenticationManager authenticationManager(AuthenticationConfiguration config)throws Exception{
            return  config.getAuthenticationManager();
        }
    }

// Configures web security settings, including public and secured endpoints, stateless session management, JWT-based request filtering, and password encoding.
