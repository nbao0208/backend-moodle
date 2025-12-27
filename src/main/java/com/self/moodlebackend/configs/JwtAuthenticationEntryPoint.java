package com.self.moodlebackend.configs;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.self.moodlebackend.models.error.ErrorResponse;
import com.self.moodlebackend.models.error.ResponseError;
import com.self.moodlebackend.shared.constants.MessageConstant;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
  @Override
  public void commence(
      HttpServletRequest request,
      HttpServletResponse response,
      AuthenticationException authException)
      throws IOException, ServletException {
    String message;
    HttpStatus status;

    if (request.getAttribute("jwt_expired") != null) {
      message = MessageConstant.TOKEN_EXPIRED;
      status = HttpStatus.UNAUTHORIZED;
    } else if (request.getAttribute("jwt_invalid") != null) {
      message = MessageConstant.INVALID_TOKEN;
      status = HttpStatus.FORBIDDEN;
    } else {
      message = authException.getMessage();
      status = HttpStatus.FORBIDDEN;
    }

    ErrorResponse errorResponse =
        ErrorResponse.builder()
            .id(UUID.randomUUID().toString())
            .error(ResponseError.builder().code(status.value()).message(message).build())
            .build();

    response.setStatus(status.value());
    response.setContentType("application/json");
    new ObjectMapper().writeValue(response.getWriter(), errorResponse);
  }
}
