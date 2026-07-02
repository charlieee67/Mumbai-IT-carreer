package com.MumbaiIT.config;

import com.MumbaiIT.security.JwtAuthenticationFilter;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/api/applications/*/status").hasAnyRole("RECRUITER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/jobs/*/applications").hasAnyRole("RECRUITER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/applications/my").hasRole("JOB_SEEKER")
                        .requestMatchers(HttpMethod.GET, "/api/jobs/*")   .permitAll()
                        .requestMatchers(HttpMethod.PUT, "/api/jobs/*")   .hasRole("RECRUITER")
//                        .requestMatchers(HttpMethod.DELETE, "/api/jobs/*").hasRole("RECRUITER")
                        .requestMatchers(HttpMethod.POST, "/api/jobs/*/apply").hasRole("JOB_SEEKER")
                        .requestMatchers("/api/role/jobseeker")
                        .hasAnyRole("JOB_SEEKER", "RECRUITER", "ADMIN")

                        .requestMatchers(HttpMethod.POST,"/api/role/jobseeker")
                        .hasAnyRole("JOB_SEEKER", "RECRUITER", "ADMIN")

                        .requestMatchers("/api/role/recruiter")
                        .hasAnyRole("RECRUITER", "ADMIN")

                        .requestMatchers("/api/role/admin")
                        .hasRole("ADMIN")

                        .anyRequest()
                        .authenticated()
                )

                .exceptionHandling(ex ->
                        ex.authenticationEntryPoint(
                                (request, response, authException) ->
                                        response.sendError(
                                                HttpServletResponse.SC_UNAUTHORIZED,
                                                "Unauthorized"
                                        )
                        )
                )
                .addFilterBefore(
                        jwtAuthFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}