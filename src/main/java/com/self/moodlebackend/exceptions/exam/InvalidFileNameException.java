package com.self.moodlebackend.exceptions.exam;

import com.self.moodlebackend.exceptions.BaseException;

public class InvalidFileNameException extends BaseException {
  public InvalidFileNameException(String message) {
    super(message);
  }

  public InvalidFileNameException(String message, Throwable cause) {
    super(message, cause);
  }

  public InvalidFileNameException(Throwable cause) {
    super(cause);
  }
}
