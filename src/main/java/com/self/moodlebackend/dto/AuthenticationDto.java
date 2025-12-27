package com.self.moodlebackend.dto;

import com.self.moodlebackend.models.requests.auth.ForgotPasswordRequestModel;
import com.self.moodlebackend.models.requests.auth.LogInRequestModel;
import com.self.moodlebackend.models.requests.auth.RegisterRequestModel;
import com.self.moodlebackend.models.requests.auth.ResetPasswordRequestModel;
import com.self.moodlebackend.models.responses.auth.AuthenticationResponseModel;
import com.self.moodlebackend.models.responses.auth.ForgotPasswordResponseModel;
import com.self.moodlebackend.models.responses.auth.ResetPasswordResponseModel;

public interface AuthenticationDto {
  AuthenticationResponseModel registerUser(RegisterRequestModel request);

  AuthenticationResponseModel loginUser(LogInRequestModel request);

  ForgotPasswordResponseModel forgotPasswordUser(ForgotPasswordRequestModel request);

  ResetPasswordResponseModel resetPassword(ResetPasswordRequestModel request);
}
