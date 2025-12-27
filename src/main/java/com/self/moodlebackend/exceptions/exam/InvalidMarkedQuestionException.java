package com.self.moodlebackend.exceptions.exam;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class InvalidMarkedQuestionException extends BaseException {

  public InvalidMarkedQuestionException() {
    super(MessageConstant.INVALID_MARKED_QUESTION);
  }

  public InvalidMarkedQuestionException(String message) {
    super(message);
  }

  public InvalidMarkedQuestionException(String message, Throwable cause) {
    super(message, cause);
  }

  public InvalidMarkedQuestionException(Throwable cause) {
    super(cause);
  }
}
