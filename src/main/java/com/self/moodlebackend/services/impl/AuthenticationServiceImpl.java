package com.self.moodlebackend.services.impl;

import com.self.moodlebackend.dto.AuthenticationDto;
import com.self.moodlebackend.exceptions.auth.InvalidRefreshTokenException;
import com.self.moodlebackend.exceptions.auth.TokenNotExpiredException;
import com.self.moodlebackend.models.requests.auth.*;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.auth.AuthenticationResponseModel;
import com.self.moodlebackend.models.responses.auth.ForgotPasswordResponseModel;
import com.self.moodlebackend.models.responses.auth.ResetPasswordResponseModel;
import com.self.moodlebackend.services.AuthenticationService;
import com.self.moodlebackend.services.JwtService;
import com.self.moodlebackend.shared.constants.MessageConstant;
import java.util.HashMap;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {
  private final AuthenticationDto authenticationDto;
  private final JwtService jwtService;
  private final UserDetailsService userDetailsService;

  @Override
  public Response<AuthenticationResponseModel> registerUser(RegisterRequestModel request) {
    return Response.<AuthenticationResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(authenticationDto.registerUser(request))
        .build();
  }

  @Override
  public Response<AuthenticationResponseModel> loginUser(LogInRequestModel request) {
    return Response.<AuthenticationResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(authenticationDto.loginUser(request))
        .build();
  }

  @Override
  public Response<ForgotPasswordResponseModel> forgotPasswordUser(
      ForgotPasswordRequestModel request) {
    return Response.<ForgotPasswordResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(authenticationDto.forgotPasswordUser(request))
        .build();
  }

  @Override
  public Response<ResetPasswordResponseModel> resetPassword(ResetPasswordRequestModel request) {
    return Response.<ResetPasswordResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(authenticationDto.resetPassword(request))
        .build();
  }

  @Override
  public Response<AuthenticationResponseModel> refreshToken(RefreshTokenRequestModel request) {
    final String username = jwtService.extractUserName(request.getRefreshToken());
    UserDetails userDetails = userDetailsService.loadUserByUsername(username);
    if (!jwtService.isRefreshTokenValid(request.getRefreshToken(), userDetails)) {
      throw new InvalidRefreshTokenException(MessageConstant.INVALID_REFRESH_TOKEN);
    }

    if (jwtService.isAccessTokenCached(request.getExpiredToken())) {
      throw new TokenNotExpiredException(MessageConstant.TOKEN_NOT_EXPIRED);
    }
    String accessToken = jwtService.generateAccessToken(new HashMap<>(), userDetails);
    jwtService.storeAccessToken(username, accessToken);

    return Response.<AuthenticationResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(
            AuthenticationResponseModel.builder()
                .accessToken(accessToken)
                .refreshToken(request.getRefreshToken())
                .userId(null)
                .build())
        .build();
  }

  @Override
  public void logout(String authorizationHeader) {
    String accessToken = authorizationHeader.substring("Bearer ".length());
    jwtService.invalidateToken(accessToken);
  }
}
