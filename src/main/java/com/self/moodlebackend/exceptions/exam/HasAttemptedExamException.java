package com.self.moodlebackend.exceptions.exam;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class HasAttemptedExamException extends BaseException {
  public HasAttemptedExamException(String message) {
    super(MessageConstant.STUDENT_ALREADY_ATTEMPTED);
  }

  public HasAttemptedExamException(String message, Throwable cause) {
    super(message, cause);
  }

  public HasAttemptedExamException(Throwable cause) {
    super(cause);
  }
}
