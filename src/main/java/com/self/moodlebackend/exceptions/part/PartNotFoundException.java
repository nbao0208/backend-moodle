package com.self.moodlebackend.exceptions.part;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class PartNotFoundException extends BaseException {

  public PartNotFoundException() {
    super(MessageConstant.PART_NOT_FOUND);
  }

  public PartNotFoundException(String message) {
    super(message);
  }

  public PartNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }

  public PartNotFoundException(Throwable cause) {
    super(cause);
  }
}
