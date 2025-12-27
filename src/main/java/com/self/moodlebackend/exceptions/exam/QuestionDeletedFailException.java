package com.self.moodlebackend.exceptions.exam;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class QuestionDeletedFailException extends BaseException {

  public QuestionDeletedFailException() {
    super(MessageConstant.QUESTIONS_DELETED_FAILED);
  }

  public QuestionDeletedFailException(String message) {
    super(message);
  }

  public QuestionDeletedFailException(String message, Throwable cause) {
    super(message, cause);
  }

  public QuestionDeletedFailException(Throwable cause) {
    super(cause);
  }
}
