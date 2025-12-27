package com.self.moodlebackend.exceptions.drives;

import com.self.moodlebackend.exceptions.BaseException;

public class GoogleDriveException extends BaseException {
  public GoogleDriveException(String message) {
    super(message);
  }

  public GoogleDriveException(String message, Throwable cause) {
    super(message, cause);
  }

  public GoogleDriveException(Throwable cause) {
    super(cause);
  }
}
