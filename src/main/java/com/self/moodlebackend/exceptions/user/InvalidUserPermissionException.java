package com.self.moodlebackend.exceptions.user;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class InvalidUserPermissionException extends BaseException {

  public InvalidUserPermissionException() {
    super(MessageConstant.INVALID_USER_PERMISSION);
  }

  public InvalidUserPermissionException(String message) {
    super(message);
  }

  public InvalidUserPermissionException(String message, Throwable cause) {
    super(message, cause);
  }

  public InvalidUserPermissionException(Throwable cause) {
    super(cause);
  }
}
