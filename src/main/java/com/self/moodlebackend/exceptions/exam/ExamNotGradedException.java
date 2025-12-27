package com.self.moodlebackend.exceptions.exam;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class ExamNotGradedException extends BaseException {

  public ExamNotGradedException() {
    super(MessageConstant.EXAM_NOT_GRADED);
  }

  public ExamNotGradedException(String message) {
    super(message);
  }

  public ExamNotGradedException(String message, Throwable cause) {
    super(message, cause);
  }

  public ExamNotGradedException(Throwable cause) {
    super(cause);
  }
}
