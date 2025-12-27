package com.self.moodlebackend.controllers;

import com.self.moodlebackend.models.requests.auth.*;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.auth.AuthenticationResponseModel;
import com.self.moodlebackend.models.responses.auth.ForgotPasswordResponseModel;
import com.self.moodlebackend.models.responses.auth.ResetPasswordResponseModel;
import com.self.moodlebackend.services.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication management", description = "Create and authenticate user")
@Slf4j
public class AuthenticationController {
  private final AuthenticationService authenticationService;

  @Operation(
      operationId = "registerUser",
      description = "Register user",
      summary = "Register a new user")
  @PostMapping(
      value = "/register",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<AuthenticationResponseModel>> registerUser(
      @RequestBody RegisterRequestModel request) {
    log.info(request.toString());
    return ResponseEntity.ok(authenticationService.registerUser(request));
  }

  @Operation(operationId = "loginUser", description = "Login user", summary = "Login an exist user")
  @PostMapping(
      value = "/login",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<AuthenticationResponseModel>> loginUser(
      @RequestBody LogInRequestModel request) {
    return ResponseEntity.ok(authenticationService.loginUser(request));
  }

  @Operation(
      operationId = "forgotPasswordUser",
      description = "Forgot password user",
      summary = "Forgot password from an exist user")
  @PostMapping(
      value = "/forgot-password",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<ForgotPasswordResponseModel>> forgotPasswordUser(
      @RequestBody ForgotPasswordRequestModel request) {
    return ResponseEntity.ok(authenticationService.forgotPasswordUser(request));
  }

  @Operation(
      operationId = "resetPassword",
      description = "Reset password",
      summary = "Reset password from user confirmed code from mail")
  @PutMapping(
      value = "/reset-password",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<ResetPasswordResponseModel>> resetPassword(
      @RequestBody ResetPasswordRequestModel request) {
    return ResponseEntity.ok(authenticationService.resetPassword(request));
  }

  @Operation(
      operationId = "refreshToken",
      description = "Refresh token",
      summary = "Refresh the access token by the refresh token")
  @PostMapping(
      value = "/refresh",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<AuthenticationResponseModel>> refreshToken(
      @RequestBody RefreshTokenRequestModel request) {
    return ResponseEntity.ok(authenticationService.refreshToken(request));
  }

  @PostMapping(value = "/logout")
  public ResponseEntity<Void> logout(@RequestHeader("Authorization") String authorizationHeader) {
    authenticationService.logout(authorizationHeader);
    return ResponseEntity.ok().build();
  }
}
