package com.self.moodlebackend.exceptions.user;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class UserNotFoundException extends BaseException {

  public UserNotFoundException() {
    super(MessageConstant.USER_NOT_FOUND);
  }

  public UserNotFoundException(String message) {
    super(message);
  }

  public UserNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }

  public UserNotFoundException(Throwable cause) {
    super(cause);
  }
}
