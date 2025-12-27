package com.self.moodlebackend.exceptions.course;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class TeacherAlreadyInCourseException extends BaseException {
  public TeacherAlreadyInCourseException() {
    super(MessageConstant.TEACHER_ALREADY_IN_COURSE);
  }

  public TeacherAlreadyInCourseException(String message) {
    super(message);
  }

  public TeacherAlreadyInCourseException(String message, Throwable cause) {
    super(message, cause);
  }

  public TeacherAlreadyInCourseException(Throwable cause) {
    super(cause);
  }
}
