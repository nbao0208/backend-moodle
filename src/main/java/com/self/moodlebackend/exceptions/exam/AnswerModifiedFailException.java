package com.self.moodlebackend.exceptions.exam;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class AnswerModifiedFailException extends BaseException {

  public AnswerModifiedFailException() {
    super(MessageConstant.ANSWERS_MODIFIED_FAILED);
  }

  public AnswerModifiedFailException(String message) {
    super(message);
  }

  public AnswerModifiedFailException(String message, Throwable cause) {
    super(message, cause);
  }

  public AnswerModifiedFailException(Throwable cause) {
    super(cause);
  }
}
