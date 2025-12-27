package com.self.moodlebackend.exceptions.auth;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class TokenNotExpiredException extends BaseException {

  public TokenNotExpiredException() {
    super(MessageConstant.TOKEN_NOT_EXPIRED);
  }

  public TokenNotExpiredException(String message) {
    super(message);
  }

  public TokenNotExpiredException(String message, Throwable cause) {
    super(message, cause);
  }

  public TokenNotExpiredException(Throwable cause) {
    super(cause);
  }
}
