package com.self.moodlebackend.configs;

import com.self.moodlebackend.utilities.MultiReadHttpServletRequest;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingResponseWrapper;

@Component
@Slf4j
@Order(1)
public class RequestLoggingFilter extends OncePerRequestFilter {
  @Override
  protected void doFilterInternal(
      HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
      throws ServletException, IOException {
    log.info(request.getRequestURI());
    if (request.getRequestURI().contains("swagger-ui")
        || request.getRequestURI().contains("api-docs")
        || request.getRequestURI().contains("/document/upload")
        || request.getRequestURI().contains("/exam/submit")
        || request.getRequestURI().contains("/exam/modify/student/assignment")
        || request.getRequestURI().contains("/exam/transform")) {
      filterChain.doFilter(request, response);
      return;
    }
    MultiReadHttpServletRequest requestWrapper = new MultiReadHttpServletRequest(request);
    ContentCachingResponseWrapper responseWrapper = new ContentCachingResponseWrapper(response);

    log.info(
        "Request {}",
        this.getContentAsString(requestWrapper.getInputStream(), StandardCharsets.UTF_8.name()));
    filterChain.doFilter(requestWrapper, responseWrapper);
    log.info(
        "Response {}",
        this.getContentAsString(
            responseWrapper.getContentInputStream(), StandardCharsets.UTF_8.name()));
    responseWrapper.copyBodyToResponse();
  }

  private String getContentAsString(InputStream content, String encoding) throws IOException {
    ByteArrayOutputStream result = new ByteArrayOutputStream();
    byte[] buffer = new byte[1024];
    int length;
    while ((length = content.read(buffer)) != -1) {
      result.write(buffer, 0, length);
    }

    return result.toString(encoding);
  }
}
