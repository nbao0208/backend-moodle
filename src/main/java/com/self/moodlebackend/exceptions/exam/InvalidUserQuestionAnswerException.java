package com.self.moodlebackend.exceptions.exam;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class InvalidUserQuestionAnswerException extends BaseException {

  public InvalidUserQuestionAnswerException() {
    super(MessageConstant.INVALID_NUMBER_USER_QUESTION_ANSWERS);
  }

  public InvalidUserQuestionAnswerException(String message) {
    super(message);
  }

  public InvalidUserQuestionAnswerException(String message, Throwable cause) {
    super(message, cause);
  }

  public InvalidUserQuestionAnswerException(Throwable cause) {
    super(cause);
  }
}
