package com.self.moodlebackend.exceptions.auth;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class InvalidRefreshTokenException extends BaseException {

  public InvalidRefreshTokenException() {
    super(MessageConstant.INVALID_REFRESH_TOKEN);
  }

  public InvalidRefreshTokenException(String message) {
    super(message);
  }

  public InvalidRefreshTokenException(String message, Throwable cause) {
    super(message, cause);
  }

  public InvalidRefreshTokenException(Throwable cause) {
    super(cause);
  }
}
