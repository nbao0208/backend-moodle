package com.self.moodlebackend.dto.impl;

import com.self.moodlebackend.dao.AuthenticationDao;
import com.self.moodlebackend.dto.AuthenticationDto;
import com.self.moodlebackend.entities.UserAccountEntity;
import com.self.moodlebackend.entities.UserEntity;
import com.self.moodlebackend.models.requests.auth.ForgotPasswordRequestModel;
import com.self.moodlebackend.models.requests.auth.LogInRequestModel;
import com.self.moodlebackend.models.requests.auth.RegisterRequestModel;
import com.self.moodlebackend.models.requests.auth.ResetPasswordRequestModel;
import com.self.moodlebackend.models.responses.auth.AuthenticationResponseModel;
import com.self.moodlebackend.models.responses.auth.ForgotPasswordResponseModel;
import com.self.moodlebackend.models.responses.auth.ResetPasswordResponseModel;
import com.self.moodlebackend.services.JwtService;
import com.self.moodlebackend.services.MailService;
import com.self.moodlebackend.shared.constants.MailEnvironment;
import java.util.HashMap;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticationDtoImpl implements AuthenticationDto {
  private final AuthenticationDao authenticationDao;
  private final JwtService jwtService;
  private final MailService mailService;

  @Override
  public AuthenticationResponseModel registerUser(RegisterRequestModel request) {
    UserAccountEntity userAccountEntity =
        authenticationDao.registerUser(
            request.getUsername(),
            request.getPassword(),
            request.getPersonalId(),
            request.getFullName(),
            request.getEmailAddress(),
            request.getCountry(),
            request.getCity());

    return this.parseAuthenticationResponseModelFromUserAccountEntity(userAccountEntity);
  }

  @Override
  public AuthenticationResponseModel loginUser(LogInRequestModel request) {
    UserAccountEntity userAccountEntity =
        authenticationDao.loginUser(request.getUsername(), request.getPassword());
    return this.parseAuthenticationResponseModelFromUserAccountEntity(userAccountEntity);
  }

  private AuthenticationResponseModel parseAuthenticationResponseModelFromUserAccountEntity(
      UserAccountEntity userAccountEntity) {
    String accessToken = jwtService.generateAccessToken(new HashMap<>(), userAccountEntity);
    String refreshToken = jwtService.generateRefreshToken(new HashMap<>(), userAccountEntity);

    jwtService.storeAccessToken(userAccountEntity.getUsername(), accessToken);
    jwtService.storeRefreshToken(userAccountEntity.getUsername(), refreshToken);

    return AuthenticationResponseModel.builder()
        .userId(userAccountEntity.getUser().getId())
        .accessToken(accessToken)
        .refreshToken(refreshToken)
        .build();
  }

  @Override
  public ForgotPasswordResponseModel forgotPasswordUser(ForgotPasswordRequestModel request) {
    UserEntity userEntity = authenticationDao.forgotPasswordUser(request.getEmail());
    String confirmCode = UUID.randomUUID().toString();
    log.info("Confirm code: {}", confirmCode);
    mailService.sentSimpleMail(request.getEmail(), MailEnvironment.MAIL_SUBJECT, confirmCode);

    return ForgotPasswordResponseModel.builder()
        .userId(userEntity.getId())
        .confirmCode(confirmCode)
        .build();
  }

  @Override
  public ResetPasswordResponseModel resetPassword(ResetPasswordRequestModel request) {
    UserEntity userEntity =
        authenticationDao.resetPassword(request.getUserId(), request.getResetPassword());
    return ResetPasswordResponseModel.builder().userId(userEntity.getId()).build();
  }
}
