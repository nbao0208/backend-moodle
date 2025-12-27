package com.self.moodlebackend.exceptions.user;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class InvalidTeacherPermissionException extends BaseException {

  public InvalidTeacherPermissionException() {
    super(MessageConstant.INVALID_TEACHER_PERMISSION);
  }

  public InvalidTeacherPermissionException(String message) {
    super(message);
  }

  public InvalidTeacherPermissionException(String message, Throwable cause) {
    super(message, cause);
  }

  public InvalidTeacherPermissionException(Throwable cause) {
    super(cause);
  }
}
