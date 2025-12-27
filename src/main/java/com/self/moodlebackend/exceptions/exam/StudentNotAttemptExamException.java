package com.self.moodlebackend.exceptions.exam;

import com.self.moodlebackend.exceptions.BaseException;

public class StudentNotAttemptExamException extends BaseException {
  public StudentNotAttemptExamException(String message) {
    super(message);
  }

  public StudentNotAttemptExamException(String message, Throwable cause) {
    super(message, cause);
  }

  public StudentNotAttemptExamException(Throwable cause) {
    super(cause);
  }
}
