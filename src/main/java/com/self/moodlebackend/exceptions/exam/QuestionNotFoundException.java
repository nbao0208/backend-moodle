package com.self.moodlebackend.exceptions.exam;

import com.self.moodlebackend.exceptions.BaseException;

public class QuestionNotFoundException extends BaseException {
  public QuestionNotFoundException(String message) {
    super(message);
  }

  public QuestionNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }

  public QuestionNotFoundException(Throwable cause) {
    super(cause);
  }
}
