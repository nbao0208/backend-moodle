package com.self.moodlebackend.exceptions.exam;

import com.self.moodlebackend.exceptions.BaseException;

public class AnswerNotBelowToQuestionException extends BaseException {
  public AnswerNotBelowToQuestionException(String message) {
    super(message);
  }

  public AnswerNotBelowToQuestionException(String message, Throwable cause) {
    super(message, cause);
  }

  public AnswerNotBelowToQuestionException(Throwable cause) {
    super(cause);
  }
}
