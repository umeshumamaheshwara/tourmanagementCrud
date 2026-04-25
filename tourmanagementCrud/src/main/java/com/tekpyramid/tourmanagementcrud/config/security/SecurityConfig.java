package com.tekpyramid.tourmanagementcrud.config.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.http.SessionCreationPolicy;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationEntryPoint authenticationEntryPoint;
    private final JwtAccessDeniedHandler accessDeniedHandler;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable())
                /*.cors(cors -> cors.disable())*/

                //  Stateless (JWT)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // ❗ Exception handling
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(authenticationEntryPoint)
                        .accessDeniedHandler(accessDeniedHandler))
                .authorizeHttpRequests(auth -> auth

                        // 🔓 Swagger
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()

                        // 🔓 Actuator
                        .requestMatchers("/actuator/**").permitAll()

                        // 🔓 Authentication
                        .requestMatchers("/auth/login").permitAll()
                        .requestMatchers("/auth/send-otp").permitAll()
                        .requestMatchers("/auth/verify-otp").permitAll()
                        .requestMatchers("/user/add").permitAll()

                        // 🔓 WEBHOOK (🔥 VERY IMPORTANT)
                        .requestMatchers("/payment/webhook").permitAll()

                        // 🔓 Public GET APIs
                        .requestMatchers(HttpMethod.GET, "/places/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/tourpackage/**").permitAll()

                        // 🔐 PAYMENT (protected)
                        .requestMatchers("/payment/**").authenticated()

                        // 🔐 ADMIN ONLY
                        .requestMatchers(HttpMethod.POST, "/places/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/places/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/places/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/tourpackage/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/tourpackage/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/tourpackage/**").hasRole("ADMIN")

                        // 🔐 Other
                        .requestMatchers("/user/getAllUsers/**").hasRole("ADMIN")
                        .requestMatchers("/user/update/**").hasAnyRole("ADMIN", "USER")

                        .anyRequest().authenticated()
                );

        //  JWT Filter
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}