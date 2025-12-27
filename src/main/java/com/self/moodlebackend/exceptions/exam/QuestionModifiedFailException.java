package com.self.moodlebackend.exceptions.exam;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class QuestionModifiedFailException extends BaseException {

  public QuestionModifiedFailException() {
    super(MessageConstant.QUESTIONS_MODIFIED_FAILED);
  }

  public QuestionModifiedFailException(String message) {
    super(message);
  }

  public QuestionModifiedFailException(String message, Throwable cause) {
    super(message, cause);
  }

  public QuestionModifiedFailException(Throwable cause) {
    super(cause);
  }
}
