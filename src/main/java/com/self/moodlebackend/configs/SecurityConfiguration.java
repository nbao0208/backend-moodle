package com.self.moodlebackend.configs;

import com.self.moodlebackend.shared.enums.Role;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfiguration {
  private final JwtAuthenticationFilter jwtAuthenticationFilter;
  private final AuthenticationProvider authenticationProvider;
  private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
  private static final String[] WHITE_LIST = {
    // Swagger
    "/api-docs",
    "/v3/api-docs",
    "/api-docs/**",
    "/v3/api-docs/**",
    "/swagger-ui/**",
    "/swagger-resources",
    "/swagger-resources/**",
    "/configuration/ui",
    "/configuration/security",
    "/swagger-ui.html",
    "/webjars/**",
    // App
    "/api/v1/auth/**",
  };

  private static final String[] NO_PERMISSIONS = {
    "/api/v1/user/**",
    "/api/v1/course/register",
    "/api/v1/course/*",
    "/api/v1/course/get/*",
    "/api/v1/course/user/*",
    "/api/v1/part/all-parts/course/*",
    "/api/v1/exam/submit",
    "/api/v1/exam/detail-result",
    "/api/v1/exam/attempt",
    "/api/v1/exam/modify/student/assignment",
    "/api/v1/course/disenroll",
    "/api/v1/course/grade/*",
    "/api/v1/course/participants/*",
    "/api/v1/user/teacher/*",
    "/api/v1/user/grade/*"
  };

  private static final String[] TEACHER_PERMISSIONS = {
    "/api/v1/course/update",
    "/api/v1/course/*/*",
    "/api/v1/part/update",
    "/api/v1/part/create",
    "/api/v1/part/delete/*/*",
    "/api/v1/document/**",
    "/api/v1/exam/update",
    "/api/v1/exam/mark",
    "/api/v1/exam",
    "/api/v1/exam/view",
    "/api/v1/exam/*/*",
    "/api/v1/exam/exam-assignments",
    "/api/v1/exam/detail-assigment/*"
  };

  private static final String[] ALLOWED_ORIGINS = {"http://localhost:3000"};

  private static final String[] ALLOWED_METHODS = {
    "GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"
  };

  @Bean
  CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration corsConfiguration = new CorsConfiguration();
    corsConfiguration.setAllowedOrigins(List.of(ALLOWED_ORIGINS));
    corsConfiguration.setAllowedMethods(List.of(ALLOWED_METHODS));
    corsConfiguration.addAllowedHeader("*");
    corsConfiguration.addExposedHeader("*");
    corsConfiguration.setAllowCredentials(true);
    corsConfiguration.setMaxAge(3600L);

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", corsConfiguration);
    return source;
  }

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http.cors(c -> c.configurationSource(corsConfigurationSource()))
        .csrf(AbstractHttpConfigurer::disable)
        .authorizeHttpRequests(
            authorizationManagerRequestMatcherRegistry ->
                authorizationManagerRequestMatcherRegistry
                    .requestMatchers(WHITE_LIST)
                    .permitAll()
                    .requestMatchers(TEACHER_PERMISSIONS)
                    .hasAnyRole(Role.TEACHER.name(), Role.ADMIN.name())
                    .requestMatchers(HttpMethod.POST, "/api/v1/course")
                    .hasAnyRole(Role.TEACHER.name(), Role.ADMIN.name())
                    .requestMatchers(NO_PERMISSIONS)
                    .hasAnyRole(Role.TEACHER.name(), Role.ADMIN.name(), Role.USER.name())
                    .requestMatchers(HttpMethod.GET, "/api/v1/course")
                    .hasAnyRole(Role.TEACHER.name(), Role.ADMIN.name(), Role.USER.name())
                    .anyRequest()
                    .authenticated())
        .sessionManagement(
            httpSecuritySessionManagementConfigurer ->
                httpSecuritySessionManagementConfigurer.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS))
        .exceptionHandling(
            httpSecurityExceptionHandlingConfigurer ->
                httpSecurityExceptionHandlingConfigurer.authenticationEntryPoint(
                    jwtAuthenticationEntryPoint))
        .authenticationProvider(authenticationProvider)
        .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

    return http.build();
  }
}
