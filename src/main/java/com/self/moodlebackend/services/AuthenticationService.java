package com.self.moodlebackend.services;

import com.self.moodlebackend.models.requests.auth.*;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.auth.AuthenticationResponseModel;
import com.self.moodlebackend.models.responses.auth.ForgotPasswordResponseModel;
import com.self.moodlebackend.models.responses.auth.ResetPasswordResponseModel;

public interface AuthenticationService {
  Response<AuthenticationResponseModel> registerUser(RegisterRequestModel request);

  Response<AuthenticationResponseModel> loginUser(LogInRequestModel request);

  Response<ForgotPasswordResponseModel> forgotPasswordUser(ForgotPasswordRequestModel request);

  Response<ResetPasswordResponseModel> resetPassword(ResetPasswordRequestModel request);

  Response<AuthenticationResponseModel> refreshToken(RefreshTokenRequestModel request);

  void logout(String authorizationHeader);
}
