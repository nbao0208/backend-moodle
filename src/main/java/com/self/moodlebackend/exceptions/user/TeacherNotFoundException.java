package com.self.moodlebackend.exceptions.user;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class TeacherNotFoundException extends BaseException {

  public TeacherNotFoundException() {
    super(MessageConstant.TEACHER_NOT_FOUND);
  }

  public TeacherNotFoundException(String message) {
    super(message);
  }

  public TeacherNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }

  public TeacherNotFoundException(Throwable cause) {
    super(cause);
  }
}
