package com.self.moodlebackend.exceptions.user;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class RoleNotFoundException extends BaseException {

  public RoleNotFoundException() {
    super(MessageConstant.ROLE_NOT_FOUND);
  }

  public RoleNotFoundException(String message) {
    super(message);
  }

  public RoleNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }

  public RoleNotFoundException(Throwable cause) {
    super(cause);
  }
}
