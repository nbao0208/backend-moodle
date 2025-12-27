package com.self.moodlebackend.controllers;

import com.self.moodlebackend.exceptions.auth.InvalidRefreshTokenException;
import com.self.moodlebackend.exceptions.auth.TokenNotExpiredException;
import com.self.moodlebackend.exceptions.course.CannotRegisterCourseException;
import com.self.moodlebackend.exceptions.course.CourseNotFoundException;
import com.self.moodlebackend.exceptions.course.TeacherAlreadyInCourseException;
import com.self.moodlebackend.exceptions.drives.GoogleDriveException;
import com.self.moodlebackend.exceptions.exam.*;
import com.self.moodlebackend.exceptions.part.PartNotFoundException;
import com.self.moodlebackend.exceptions.user.*;
import com.self.moodlebackend.models.error.ErrorResponse;
import com.self.moodlebackend.models.error.ResponseError;
import io.jsonwebtoken.ExpiredJwtException;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalControllerExceptionHandler {
  @ExceptionHandler({
    InvalidRefreshTokenException.class,
    TokenNotExpiredException.class,
    ExpiredJwtException.class,
    TeacherAlreadyInCourseException.class,
    CannotRegisterCourseException.class
  })
  public ResponseEntity<ErrorResponse> handleTokenException(Exception e) {
    ErrorResponse errorResponse =
        ErrorResponse.builder()
            .id(UUID.randomUUID().toString())
            .error(
                ResponseError.builder()
                    .message(e.getMessage())
                    .code(HttpStatus.BAD_REQUEST.value())
                    .build())
            .build();
    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler({
    CourseNotFoundException.class,
    PartNotFoundException.class,
    UserNotFoundException.class,
    TeacherNotFoundException.class,
    ExamNotFoundException.class,
    EmailNotFoundException.class,
    RoleNotFoundException.class,
    QuestionNotFoundException.class
  })
  public ResponseEntity<ErrorResponse> handleNotFoundException(Exception e) {
    ErrorResponse errorResponse =
        ErrorResponse.builder()
            .id(UUID.randomUUID().toString())
            .error(
                ResponseError.builder()
                    .code(HttpStatus.NOT_FOUND.value())
                    .message(e.getMessage())
                    .build())
            .build();

    return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(GoogleDriveException.class)
  public ResponseEntity<ErrorResponse> handleGoogleDriveException(GoogleDriveException e) {
    ErrorResponse errorResponse =
        ErrorResponse.builder()
            .id(UUID.randomUUID().toString())
            .error(
                ResponseError.builder()
                    .code(HttpStatus.GATEWAY_TIMEOUT.value())
                    .message(e.getMessage())
                    .build())
            .build();

    return new ResponseEntity<>(errorResponse, HttpStatus.GATEWAY_TIMEOUT);
  }

  @ExceptionHandler({
    InvalidUserPermissionException.class,
    InvalidTeacherPermissionException.class,
    StudentNotAttemptExamException.class,
    HasAttemptedExamException.class
  })
  public ResponseEntity<ErrorResponse> handleInvalidPermissionException(Exception e) {
    ErrorResponse errorResponse =
        ErrorResponse.builder()
            .id(UUID.randomUUID().toString())
            .error(
                ResponseError.builder()
                    .code(HttpStatus.FORBIDDEN.value())
                    .message(e.getMessage())
                    .build())
            .build();

    return new ResponseEntity<>(errorResponse, HttpStatus.FORBIDDEN);
  }

  @ExceptionHandler({
    AnswerModifiedFailException.class,
    QuestionModifiedFailException.class,
    QuestionDeletedFailException.class
  })
  public ResponseEntity<ErrorResponse> handleModifiedOrDeletedFailException(Exception e) {
    ErrorResponse errorResponse =
        ErrorResponse.builder()
            .id(UUID.randomUUID().toString())
            .error(
                ResponseError.builder()
                    .code(HttpStatus.FORBIDDEN.value())
                    .message(e.getMessage())
                    .build())
            .build();

    return new ResponseEntity<>(errorResponse, HttpStatus.FORBIDDEN);
  }

  @ExceptionHandler({
    AnswerNotBelowToQuestionException.class,
    InvalidFileNameException.class,
    InvalidMarkedQuestionException.class,
    InvalidUserQuestionAnswerException.class
  })
  public ResponseEntity<ErrorResponse> handleBadRequestInExamException(Exception e) {
    ErrorResponse errorResponse =
        ErrorResponse.builder()
            .id(UUID.randomUUID().toString())
            .error(
                ResponseError.builder()
                    .code(HttpStatus.BAD_REQUEST.value())
                    .message(e.getMessage())
                    .build())
            .build();

    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(ExamNotGradedException.class)
  public ResponseEntity<ErrorResponse> handleExamNotGradedException(ExamNotGradedException e) {
    ErrorResponse errorResponse =
        ErrorResponse.builder()
            .id(UUID.randomUUID().toString())
            .error(
                ResponseError.builder()
                    .code(HttpStatus.FORBIDDEN.value())
                    .message(e.getMessage())
                    .build())
            .build();

    return new ResponseEntity<>(errorResponse, HttpStatus.FORBIDDEN);
  }

  @ExceptionHandler({RuntimeException.class, IllegalArgumentException.class})
  public ResponseEntity<ErrorResponse> handleRuntimeException(Exception e) {
    ErrorResponse errorResponse =
        ErrorResponse.builder()
            .id(UUID.randomUUID().toString())
            .error(
                ResponseError.builder()
                    .code(HttpStatus.BAD_REQUEST.value())
                    .message(e.getMessage())
                    .build())
            .build();

    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
  }
}
