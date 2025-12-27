package com.self.moodlebackend.exceptions.course;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class CannotRegisterCourseException extends BaseException {

  public CannotRegisterCourseException() {
    super(MessageConstant.CANNOT_REGISTER_COURSE);
  }

  public CannotRegisterCourseException(String message) {
    super(message);
  }

  public CannotRegisterCourseException(String message, Throwable cause) {
    super(message, cause);
  }

  public CannotRegisterCourseException(Throwable cause) {
    super(cause);
  }
}
