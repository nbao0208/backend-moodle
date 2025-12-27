package com.self.moodlebackend.exceptions.course;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class CourseNotFoundException extends BaseException {

  public CourseNotFoundException() {
    super(MessageConstant.COURSE_NOT_FOUND);
  }

  public CourseNotFoundException(String message) {
    super(message);
  }

  public CourseNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }

  public CourseNotFoundException(Throwable cause) {
    super(cause);
  }
}
