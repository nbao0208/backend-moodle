package com.self.moodlebackend.shared.constants;

public class MessageConstant {
  // Exam related messages
  public static final String INVALID_TEACHER_PERMISSION = "Invalid teacher permission";
  public static final String INVALID_USER_PERMISSION = "Invalid user permission";
  public static final String INVALID_USER_PERMISSION_COURSE =
      "Invalid user permission of this course";
  public static final String INVALID_NUMBER_USER_QUESTION_ANSWERS =
      "Invalid number of user question answers";
  public static final String EXAM_NOT_GRADED = "Exam was not graded yet";
  public static final String INVALID_MARKED_QUESTION = "Invalid marked question";
  public static final String QUESTIONS_DELETED_FAILED = "Questions deleted failed";
  public static final String QUESTIONS_MODIFIED_FAILED = "Questions modified failed";
  public static final String ANSWERS_MODIFIED_FAILED = "Answers modified failed";
  public static final String INVALID_EXAM_ID = "Invalid exam id: %s";
  public static final String INVALID_USER_ID = "Invalid user id: %s";
  public static final String STUDENT_DID_NOT_ATTEMPT_EXAM = "Student did not attempt exam";
  public static final String QUESTION_DOES_NOT_EXIST = "Question %s does not exist";
  public static final String QUESTION_NOT_FOUND = "Question: %s not found";
  public static final String EXAM_NOT_FOUND = "Exam not found";
  public static final String STUDENT_ALREADY_ATTEMPTED = "Student already attempted";

  // Authentication related messages
  public static final String INVALID_REFRESH_TOKEN = "Invalid refresh token";
  public static final String TOKEN_NOT_EXPIRED = "Token hasn't expired";
  public static final String TOKEN_EXPIRED = "Token has expired";
  public static final String INVALID_TOKEN = "Invalid token";
  public static final String AUTHORIZATION_FAILED = "Authorization failed";

  // Document related messages
  public static final String INVALID_PART_ID = "Invalid part id";
  public static final String INVALID_DOCUMENT_ID = "Invalid document id";

  // Dynamic message templates
  public static final String INVALID_ANSWER_ID_WITH_QUESTION_ID =
      "Invalid answer id with question id: %s";
  public static final String INVALID_FILE_NAME = "Invalid file name: %s";

  // Part related messages
  public static final String PART_NOT_FOUND = "Part %s not found";

  // User related messages
  public static final String USER_NOT_FOUND = "User %s not found";
  public static final String TEACHER_NOT_FOUND = "Teacher %s not found";
  public static final String EMAIL_UNEXIST = "Email %s does not exist";
  public static final String ROLE_NOT_FOUND = "Role %s not found";

  // Course related messages
  public static final String COURSE_NOT_FOUND = "Course %s not found";
  public static final String CANNOT_REGISTER_COURSE = "Cannot register course";
  public static final String TEACHER_ALREADY_IN_COURSE = "Teacher is already in course";

  // OCR service related messages
  public static final String NOT_AN_IMAGE = "Invalid file extension: only image files are allowed";
  public static final String OCR_SERVICE_ISSUE = "OCR service returned non-OK status: ";
  public static final String FAILED_TO_READ_FILE_CONTENT = "Failed to read file content";
  public static final String FILE_NOT_AVAILABLE = "File is empty or null";
}
