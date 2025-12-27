package com.self.moodlebackend.exceptions.user;

import com.self.moodlebackend.exceptions.BaseException;
import com.self.moodlebackend.shared.constants.MessageConstant;

public class EmailNotFoundException extends BaseException {

  public EmailNotFoundException() {
    super(MessageConstant.EMAIL_UNEXIST);
  }

  public EmailNotFoundException(String message) {
    super(message);
  }

  public EmailNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }

  public EmailNotFoundException(Throwable cause) {
    super(cause);
  }
}
