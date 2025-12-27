package com.self.moodlebackend.exceptions.exam;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class ExamNotFoundException extends BaseException {

  public ExamNotFoundException() {
    super(MessageConstant.EXAM_NOT_FOUND);
  }

  public ExamNotFoundException(String message) {
    super(message);
  }

  public ExamNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }

  public ExamNotFoundException(Throwable cause) {
    super(cause);
  }
}
