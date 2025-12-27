package com.self.moodlebackend.dao.impl;

import com.self.moodlebackend.dao.ExamDao;
import com.self.moodlebackend.entities.*;
import com.self.moodlebackend.exceptions.drives.GoogleDriveException;
import com.self.moodlebackend.exceptions.exam.*;
import com.self.moodlebackend.exceptions.part.PartNotFoundException;
import com.self.moodlebackend.exceptions.user.InvalidTeacherPermissionException;
import com.self.moodlebackend.exceptions.user.InvalidUserPermissionException;
import com.self.moodlebackend.exceptions.user.UserNotFoundException;
import com.self.moodlebackend.models.exam.*;
import com.self.moodlebackend.repositories.*;
import com.self.moodlebackend.services.FileUploader;
import com.self.moodlebackend.shared.constants.MessageConstant;
import com.self.moodlebackend.shared.enums.ExamStatus;
import com.self.moodlebackend.shared.enums.FileStatus;
import com.self.moodlebackend.shared.enums.QuestionType;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Repository
@RequiredArgsConstructor
public class ExamDaoImpl implements ExamDao {
  private final PartRepository partRepository;
  private final TeacherCourseRepository teacherCourseRepository;
  private final ExamRepository examRepository;
  private final QuestionRepository questionRepository;
  private final AnswerRepository answerRepository;
  private final UserCourseRepository userCourseRepository;
  private final UserRepository userRepository;
  private final ExamAttemptRepository examAttemptRepository;
  private final UserQuestionAnswerRepository userQuestionAnswerRepository;
  private final AnswerFileRepository answerFileRepository;
  private final SelectedAnswerRepository selectedAnswerRepository;
  private final CourseRepository courseRepository;
  private final FileUploader googleDriveServiceVer2;
  private final FileUploader gcsService;

  @Override
  public Map.Entry<ExamEntity, Map<QuestionEntity, List<AnswerEntity>>> createExam(
      UUID partId,
      UUID teacherId,
      String title,
      String description,
      LocalDate beginDate,
      LocalDate endDate,
      int timeLimit,
      boolean isPublished,
      boolean isHomework,
      float totalScore,
      List<BasicQuestionModel<BasicChoiceAnswerModel>> questions) {
    PartEntity partEntity =
        partRepository
            .findById(partId)
            .orElseThrow(() -> new PartNotFoundException(MessageConstant.INVALID_PART_ID));
    TeacherCourseEntity teacherCourseEntity =
        teacherCourseRepository
            .findByCourse_IdAndTeacher_Id(partEntity.getCourse().getId(), teacherId)
            .orElseThrow(
                () ->
                    new InvalidTeacherPermissionException(
                        MessageConstant.INVALID_TEACHER_PERMISSION));
    ExamEntity examEntity =
        examRepository.save(
            ExamEntity.builder()
                .part(partEntity)
                .teacher(teacherCourseEntity.getTeacher())
                .title(title)
                .description(description)
                .beginDate(
                    beginDate
                        .atTime(LocalTime.now())
                        .atZone(ZoneId.of("Asia/Ho_Chi_Minh"))
                        .toOffsetDateTime())
                .endDate(
                    endDate
                        .atTime(LocalTime.now())
                        .atZone(ZoneId.of("Asia/Ho_Chi_Minh"))
                        .toOffsetDateTime())
                .timeLimit(timeLimit)
                .isPublished(isPublished)
                .isHomework(isHomework)
                .totalScore(totalScore)
                .createdBy(teacherId)
                .modifiedBy(teacherId)
                .build());

    return Map.entry(examEntity, this.createQuestionsAndAnswers(examEntity, questions, teacherId));
  }

  @Override
  public Map.Entry<ExamEntity, Map<QuestionEntity, List<AnswerEntity>>> viewExam(
      UUID examId, UUID teacherId) {
    ExamEntity examEntity =
        examRepository
            .findById(examId)
            .orElseThrow(
                () ->
                    new ExamNotFoundException(
                        String.format(MessageConstant.INVALID_EXAM_ID, examId)));
    if (!this.isValidTeacherPermission(examEntity, teacherId)) {
      throw new InvalidTeacherPermissionException(MessageConstant.INVALID_TEACHER_PERMISSION);
    }
    List<QuestionEntity> questionEntities = questionRepository.findAllByExam_Id(examId);

    return Map.entry(
        examEntity,
        this.getAllQuestionDetails(
            questionEntities.stream()
                .filter(questionEntity -> !questionEntity.isDeleted())
                .toList()));
  }

  @Override
  public Map.Entry<ExamEntity, Map<QuestionEntity, List<AnswerEntity>>> updateExam(
      UUID examId,
      UUID teacherId,
      String title,
      String description,
      LocalDate beginDate,
      LocalDate endDate,
      int timeLimit,
      boolean isPublished,
      float totalScore,
      List<UUID> deletedQuestionIds,
      List<BasicQuestionModel<BasicChoiceAnswerModel>> addQuestions,
      List<BasicModifiedQuestionModel> modifiedQuestions) {
    ExamEntity examEntity =
        this.modifyExam(
            examId,
            teacherId,
            title,
            description,
            beginDate,
            endDate,
            timeLimit,
            isPublished,
            totalScore);

    this.deleteQuestionByQuestionId(examId, deletedQuestionIds, teacherId);
    Map<QuestionEntity, List<AnswerEntity>> addedQuestionsAndAnswers =
        this.createQuestionsAndAnswers(examEntity, addQuestions, teacherId);
    Map<QuestionEntity, List<AnswerEntity>> modifiedQuestionHasAddedAnswers =
        this.modifyQuestionByModifiedQuestionModel(modifiedQuestions, examId, teacherId);

    addedQuestionsAndAnswers.putAll(modifiedQuestionHasAddedAnswers);
    return Map.entry(examEntity, addedQuestionsAndAnswers);
  }

  @Override
  public Map.Entry<ExamEntity, Map<QuestionEntity, List<AnswerEntity>>> attemptExam(
      UUID examId, UUID userId) {
    ExamEntity examEntity =
        examRepository
            .findById(examId)
            .orElseThrow(
                () ->
                    new ExamNotFoundException(
                        String.format(MessageConstant.INVALID_EXAM_ID, examId)));
    UserEntity userEntity =
        userRepository
            .findById(userId)
            .orElseThrow(
                () ->
                    new UserNotFoundException(
                        String.format(MessageConstant.INVALID_USER_ID, userId)));

    if (!examEntity.isPublished() || !this.isValidUserPermission(examEntity, userId)) {
      throw new InvalidUserPermissionException(MessageConstant.INVALID_USER_PERMISSION);
    }

    if (this.isAttempt(examId, userId)) {
      throw new HasAttemptedExamException(MessageConstant.STUDENT_ALREADY_ATTEMPTED);
    }

    examAttemptRepository.save(
        ExamAttemptEntity.builder()
            .student(userEntity)
            .exam(examEntity)
            .finalScore(0)
            .startAt(OffsetDateTime.now())
            .submittedAt(OffsetDateTime.now())
            .status(ExamStatus.IN_PROGRESS)
            .build());

    List<QuestionEntity> questionEntities = questionRepository.findAllByExam_Id(examId);

    return Map.entry(
        examEntity,
        this.getAllQuestionDetails(
            questionEntities.stream()
                .filter(questionEntity -> !questionEntity.isDeleted())
                .toList()));
  }

  private boolean isAttempt(UUID examId, UUID studentId) {
    return examAttemptRepository.findByExam_IdAndStudent_Id(examId, studentId).isPresent();
  }

  @Override
  public ExamAttemptEntity submitExam(
      List<MultipartFile> submittedFiles,
      UUID studentId,
      UUID examId,
      List<BasicQuestionAnsweredModel> questionsAnswered) {
    ExamAttemptEntity examAttemptEntity =
        examAttemptRepository
            .findByExam_IdAndStudent_Id(examId, studentId)
            .orElseThrow(
                () ->
                    new StudentNotAttemptExamException(
                        MessageConstant.STUDENT_DID_NOT_ATTEMPT_EXAM));
    if (examAttemptEntity.getStatus().equals(ExamStatus.SUBMITTED)) {
      throw new HasAttemptedExamException(MessageConstant.STUDENT_ALREADY_ATTEMPTED);
    }
    examAttemptEntity.setSubmittedAt(OffsetDateTime.now());
    examAttemptEntity.setStatus(ExamStatus.SUBMITTED);
    this.handleSubmittedFiles(submittedFiles, examAttemptEntity);
    this.handleBasicQuestionsAnswered(examAttemptEntity, questionsAnswered);
    return examAttemptEntity;
  }

  @Override
  public ExamAttemptEntity markExam(
      UUID teacherId,
      UUID studentId,
      UUID examId,
      List<BasicMarkedQuestionModel> markedQuestions,
      String teacherComment) {
    ExamAttemptEntity examAttemptEntity =
        examAttemptRepository
            .findByExam_IdAndStudent_Id(examId, studentId)
            .orElseThrow(
                () ->
                    new StudentNotAttemptExamException(
                        MessageConstant.STUDENT_DID_NOT_ATTEMPT_EXAM));
    List<UUID> markingQuestionId = this.getAllQuestionIdsInBasicMarkQuestionModels(markedQuestions);
    List<UserQuestionAnswerEntity> userQuestionsAnswers =
        userQuestionAnswerRepository.findAllQuestionsByAttemptIdAndQuestionIds(
            examAttemptEntity.getId(), markingQuestionId);
    if (userQuestionsAnswers.size() != markedQuestions.size()) {
      throw new InvalidUserQuestionAnswerException(
          MessageConstant.INVALID_NUMBER_USER_QUESTION_ANSWERS);
    }

    double finalScore = this.markExamByModel(userQuestionsAnswers, markedQuestions, teacherId);

    examAttemptEntity.setStatus(ExamStatus.GRADED);
    examAttemptEntity.setTeacherComment(teacherComment);
    examAttemptEntity.setFinalScore((float) finalScore);
    ExamAttemptEntity examAttemptEntityResponse = examAttemptRepository.save(examAttemptEntity);

    this.updateStudentCourseFinalGrade(examAttemptEntity);
    return examAttemptEntityResponse;
  }

  private void updateStudentCourseFinalGrade(ExamAttemptEntity examAttemptEntity) {
    UUID courseId = examAttemptEntity.getExam().getPart().getCourse().getId();
    UserCourseEntity userCourseEntity =
        userCourseRepository
            .findByUser_IdAndCourse_Id(examAttemptEntity.getStudent().getId(), courseId)
            .orElseThrow(
                () -> new InvalidUserPermissionException(MessageConstant.INVALID_USER_PERMISSION));
    List<ExamAttemptEntity> examsOfCourse =
        examAttemptRepository.findAllByCourseId(courseId, examAttemptEntity.getStudent().getId());
    double finalScore =
        examsOfCourse.stream()
            .collect(Collectors.averagingDouble(ExamAttemptEntity::getFinalScore));
    userCourseEntity.setFinalGrade((float) finalScore);
    userCourseRepository.save(userCourseEntity);
  }

  @Override
  public List<ExamAttemptEntity> getAllExamAssignments(UUID teacherId, UUID examId) {
    ExamEntity examEntity =
        examRepository
            .findById(examId)
            .orElseThrow(
                () ->
                    new ExamNotFoundException(
                        String.format(MessageConstant.INVALID_EXAM_ID, examId)));
    if (!this.isValidTeacherPermission(examEntity, teacherId)) {
      throw new InvalidTeacherPermissionException(MessageConstant.INVALID_TEACHER_PERMISSION);
    }
    return examAttemptRepository.findAllByExam_Id(examId);
  }

  @Override
  public Map.Entry<ExamAttemptEntity, List<UserQuestionAnswerEntity>> getStudentDetailAssignment(
      UUID examAttemptId, UUID teacherId) {
    ExamAttemptEntity examAttemptEntity =
        examAttemptRepository
            .findById(examAttemptId)
            .orElseThrow(
                () -> new IllegalArgumentException(MessageConstant.STUDENT_DID_NOT_ATTEMPT_EXAM));
    if (!this.isValidTeacherPermission(examAttemptEntity.getExam(), teacherId)) {
      throw new InvalidTeacherPermissionException(MessageConstant.INVALID_TEACHER_PERMISSION);
    }
    return Map.entry(
        examAttemptEntity, userQuestionAnswerRepository.findAllByAttempt_Id(examAttemptId));
  }

  @Override
  public List<SelectedAnswerEntity> getAllSelectedAnswersOfUserQuestionAnswer(
      UserQuestionAnswerEntity userQuestionAnswerEntity) {
    return selectedAnswerRepository.findAllByUserQuestionAnswer_Id(
        userQuestionAnswerEntity.getId());
  }

  @Override
  public List<AnswerFileEntity> getAllAnswerFilesOfUserQuestionAnswer(
      UserQuestionAnswerEntity userQuestionAnswerEntity) {
    return answerFileRepository
        .findAllByUserQuestionAnswer_Id(userQuestionAnswerEntity.getId())
        .stream()
        .filter(
            answerFileEntity ->
                !answerFileEntity.isDeleted()
                    && !answerFileEntity.getStatus().equals(FileStatus.ERROR))
        .toList();
  }

  @Override
  public List<AnswerEntity> getAllAnswersOfQuestion(UUID questionId) {
    return answerRepository.findAllByQuestion_Id(questionId);
  }

  @Override
  public Map.Entry<ExamAttemptEntity, List<UserQuestionAnswerEntity>> getDetailResult(
      UUID studentId, UUID examId) {
    ExamAttemptEntity examAttemptEntity =
        examAttemptRepository
            .findByExam_IdAndStudent_Id(examId, studentId)
            .orElseThrow(
                () ->
                    new StudentNotAttemptExamException(
                        MessageConstant.STUDENT_DID_NOT_ATTEMPT_EXAM));
    if (!this.isValidUserPermission(examAttemptEntity.getExam(), studentId)) {
      throw new InvalidUserPermissionException(MessageConstant.INVALID_USER_PERMISSION_COURSE);
    }

    if (examAttemptEntity.getStatus().equals(ExamStatus.GRADED)
        || examAttemptEntity.getExam().isHomework()) {
      return Map.entry(
          examAttemptEntity,
          userQuestionAnswerRepository.findAllByAttempt_Id(examAttemptEntity.getId()));
    }

    throw new ExamNotFoundException(MessageConstant.EXAM_NOT_GRADED);
  }

  @Override
  public void deleteExam(UUID examId, UUID teacherId) {
    ExamEntity examEntity =
        examRepository
            .findById(examId)
            .orElseThrow(
                () ->
                    new ExamNotFoundException(
                        String.format(MessageConstant.INVALID_EXAM_ID, examId)));
    examEntity.setDeleted(true);
    examEntity.setModifiedBy(teacherId);
    examRepository.save(examEntity);
  }

  @Override
  public boolean modifyAssignment(
      UUID userId,
      UUID examId,
      List<UUID> updatedFileQuestions,
      List<BasicQuestionAnsweredModel> updatedQuestions,
      List<MultipartFile> updatedFiles) {
    ExamEntity examEntity =
        examRepository
            .findById(examId)
            .orElseThrow(() -> new ExamNotFoundException(MessageConstant.EXAM_NOT_FOUND));
    if (!this.isAttempt(examId, userId)) {
      throw new InvalidUserPermissionException(MessageConstant.INVALID_USER_PERMISSION);
    }
    if (!examEntity.isHomework()) {
      throw new InvalidUserPermissionException(MessageConstant.INVALID_USER_PERMISSION);
    }
    if (examEntity.getEndDate().isBefore(OffsetDateTime.now())) {
      throw new InvalidUserPermissionException(MessageConstant.INVALID_USER_PERMISSION);
    }

    this.updateNonFileQuestionAnswer(userId, examEntity, updatedQuestions);
    this.updateFileQuestionAnswer(userId, examEntity, updatedFileQuestions, updatedFiles);

    return true;
  }

  private void updateFileQuestionAnswer(
      UUID studentId,
      ExamEntity examEntity,
      List<UUID> updatedFileQuestions,
      List<MultipartFile> updatedFiles) {
    if (updatedFileQuestions.isEmpty()) {
      return;
    }
    ExamAttemptEntity examAttemptEntity =
        examAttemptRepository
            .findByExam_IdAndStudent_Id(examEntity.getId(), studentId)
            .orElseThrow(
                () -> new InvalidUserPermissionException(MessageConstant.INVALID_USER_PERMISSION));
    List<UserQuestionAnswerEntity> userQuestionAnswerEntities =
        updatedFileQuestions.stream()
            .map(
                updateFileQuestion -> {
                  UserQuestionAnswerEntity userQuestionAnswerEntity =
                      userQuestionAnswerRepository
                          .findByQuestion_IdAndAttempt_Id(
                              updateFileQuestion, examAttemptEntity.getId())
                          .orElseThrow(
                              () ->
                                  new AnswerModifiedFailException(
                                      MessageConstant.QUESTION_NOT_FOUND));
                  userQuestionAnswerEntity.setModifiedBy(studentId);
                  userQuestionAnswerEntity.setModifiedAt(OffsetDateTime.now());
                  List<AnswerFileEntity> currentAnswerFileEntities =
                      answerFileRepository.findAllByUserQuestionAnswer_Id(
                          userQuestionAnswerEntity.getId());
                  currentAnswerFileEntities.forEach(
                      currentAnswerFileEntity -> currentAnswerFileEntity.setDeleted(true));
                  answerFileRepository.saveAll(currentAnswerFileEntities);
                  return userQuestionAnswerEntity;
                })
            .toList();
    userQuestionAnswerRepository.saveAll(userQuestionAnswerEntities);
    this.handleSubmittedFiles(updatedFiles, examAttemptEntity);
  }

  private void updateNonFileQuestionAnswer(
      UUID studentId, ExamEntity examEntity, List<BasicQuestionAnsweredModel> updatedQuestions) {
    if (updatedQuestions.isEmpty()) {
      return;
    }
    ExamAttemptEntity examAttemptEntity =
        examAttemptRepository
            .findByExam_IdAndStudent_Id(examEntity.getId(), studentId)
            .orElseThrow(
                () -> new InvalidUserPermissionException(MessageConstant.INVALID_USER_PERMISSION));
    List<UserQuestionAnswerEntity> userQuestionAnswerEntities =
        updatedQuestions.stream()
            .map(
                updatedQuestion -> {
                  UserQuestionAnswerEntity userQuestionAnswerEntity =
                      userQuestionAnswerRepository
                          .findByQuestion_IdAndAttempt_Id(
                              updatedQuestion.getQuestionId(), examAttemptEntity.getId())
                          .orElseThrow(
                              () ->
                                  new QuestionNotFoundException(
                                      MessageConstant.QUESTION_NOT_FOUND));
                  userQuestionAnswerEntity.setAnswerContent(updatedQuestion.getAnswerContent());
                  userQuestionAnswerEntity.setModifiedBy(studentId);
                  userQuestionAnswerEntity.setModifiedAt(OffsetDateTime.now());

                  if (!userQuestionAnswerEntity
                      .getQuestion()
                      .getQuestionType()
                      .equals(QuestionType.ESSAY)) {
                    List<SelectedAnswerEntity> currentAnswers =
                        selectedAnswerRepository.findAllByUserQuestionAnswer_Id(
                            userQuestionAnswerEntity.getId());
                    List<UUID> duplicateAnswerIds = new ArrayList<>();
                    currentAnswers.forEach(
                        currentAnswer -> {
                          if (!updatedQuestion
                              .getChoiceAnswerIds()
                              .contains(currentAnswer.getAnswer().getId())) {
                            currentAnswer.setDeleted(true);
                          } else {
                            duplicateAnswerIds.add(currentAnswer.getAnswer().getId());
                          }
                        });
                    updatedQuestion
                        .getChoiceAnswerIds()
                        .forEach(
                            newAnswerId -> {
                              if (!duplicateAnswerIds.contains(newAnswerId)) {
                                currentAnswers.add(
                                    SelectedAnswerEntity.builder()
                                        .userQuestionAnswer(userQuestionAnswerEntity)
                                        .answer(
                                            answerRepository
                                                .findById(newAnswerId)
                                                .orElseThrow(
                                                    () ->
                                                        new AnswerModifiedFailException(
                                                            MessageConstant
                                                                .ANSWERS_MODIFIED_FAILED)))
                                        .build());
                              }
                              SelectedAnswerEntity currentAnswer =
                                  currentAnswers.stream()
                                      .filter(
                                          selectedAnswer ->
                                              selectedAnswer
                                                  .getAnswer()
                                                  .getId()
                                                  .equals(newAnswerId))
                                      .findFirst()
                                      .orElse(null);
                              if (currentAnswer != null && currentAnswer.isDeleted()) {
                                int foundIndex = currentAnswers.indexOf(currentAnswer);
                                currentAnswer.setDeleted(false);
                                currentAnswers.set(foundIndex, currentAnswer);
                              }
                            });
                    selectedAnswerRepository.saveAll(currentAnswers);
                  }
                  return userQuestionAnswerEntity;
                })
            .toList();
    userQuestionAnswerRepository.saveAll(userQuestionAnswerEntities);
  }

  private double markExamByModel(
      List<UserQuestionAnswerEntity> userQuestionsAnswers,
      List<BasicMarkedQuestionModel> markedQuestions,
      UUID teacherId) {
    List<Float> markedScore = new ArrayList<>();
    userQuestionsAnswers.forEach(
        userQuestionAnswerEntity -> {
          BasicMarkedQuestionModel model =
              this.getMarkQuestionModelByQuestionId(
                  markedQuestions, userQuestionAnswerEntity.getQuestion().getId());
          if (model == null) {
            throw new InvalidMarkedQuestionException(MessageConstant.INVALID_MARKED_QUESTION);
          }
          userQuestionAnswerEntity.setScore(model.getScore());
          userQuestionAnswerEntity.setTeacherFeedback(model.getTeacherFeedback());
          userQuestionAnswerEntity.setModifiedBy(teacherId);
          markedScore.add(model.getScore());
        });

    userQuestionAnswerRepository.saveAll(userQuestionsAnswers);
    return markedScore.stream().mapToDouble(Float::doubleValue).sum();
  }

  private BasicMarkedQuestionModel getMarkQuestionModelByQuestionId(
      List<BasicMarkedQuestionModel> markedQuestions, UUID questionId) {
    return markedQuestions.stream()
        .filter(model -> model.getQuestionId().equals(questionId))
        .findFirst()
        .orElse(null);
  }

  private List<UUID> getAllQuestionIdsInBasicMarkQuestionModels(
      List<BasicMarkedQuestionModel> markedQuestions) {
    return markedQuestions.stream()
        .map(BasicMarkedQuestionModel::getQuestionId)
        .collect(Collectors.toList());
  }

  private void handleBasicQuestionsAnswered(
      ExamAttemptEntity examAttemptEntity, List<BasicQuestionAnsweredModel> questionsAnswered) {
    questionsAnswered.forEach(
        question -> {
          QuestionEntity questionEntity =
              questionRepository
                  .findById(question.getQuestionId())
                  .orElseThrow(
                      () ->
                          new QuestionNotFoundException(
                              String.format(
                                  MessageConstant.QUESTION_DOES_NOT_EXIST,
                                  question.getQuestionId().toString())));
          UserQuestionAnswerEntity userQuestionAnswerEntity =
              userQuestionAnswerRepository.save(
                  UserQuestionAnswerEntity.builder()
                      .attempt(examAttemptEntity)
                      .question(questionEntity)
                      .answerContent(question.getAnswerContent())
                      .createdBy(examAttemptEntity.getStudent().getId())
                      .modifiedBy(examAttemptEntity.getStudent().getId())
                      .build());

          if (!questionEntity.getQuestionType().equals(QuestionType.ESSAY)) {
            this.handleChoiceAnswer(userQuestionAnswerEntity, question.getChoiceAnswerIds());
          }
        });
  }

  private void handleChoiceAnswer(
      UserQuestionAnswerEntity userQuestionAnswerEntity, List<UUID> choiceAnswerIds) {
    List<AnswerEntity> answerEntities = answerRepository.findAllByAnswerIds(choiceAnswerIds);
    List<SelectedAnswerEntity> selectedAnswerEntities =
        answerEntities.stream()
            .map(
                answer -> {
                  if (!answer
                      .getQuestion()
                      .getId()
                      .equals(userQuestionAnswerEntity.getQuestion().getId())) {
                    throw new AnswerNotBelowToQuestionException(
                        String.format(
                            MessageConstant.INVALID_ANSWER_ID_WITH_QUESTION_ID,
                            answer.getQuestion().getId()));
                  }

                  return SelectedAnswerEntity.builder()
                      .answer(answer)
                      .userQuestionAnswer(userQuestionAnswerEntity)
                      .build();
                })
            .toList();
    this.gradeSelectedAnswerQuestion(userQuestionAnswerEntity, answerEntities);
    selectedAnswerRepository.saveAll(selectedAnswerEntities);
    userQuestionAnswerRepository.save(userQuestionAnswerEntity);
  }

  private void gradeSelectedAnswerQuestion(
      UserQuestionAnswerEntity userQuestionAnswerEntity,
      List<AnswerEntity> selectedAnswerEntities) {
    userQuestionAnswerEntity.setScore(
        selectedAnswerEntities.stream().allMatch(AnswerEntity::getIsCorrect)
            ? userQuestionAnswerEntity.getQuestion().getScore()
            : 0);
  }

  private void handleSubmittedFiles(
      List<MultipartFile> submittedFiles, ExamAttemptEntity examAttemptEntity) {
    if (submittedFiles == null) {
      return;
    }
    submittedFiles.forEach(
        submittedFile -> {
          Map.Entry<String, String> parsedFileName =
              this.parseFileName(Objects.requireNonNull(submittedFile.getOriginalFilename()));
          String fileName = parsedFileName.getKey();
          UUID questionId = UUID.fromString(parsedFileName.getValue());
          QuestionEntity questionEntity =
              questionRepository
                  .findById(questionId)
                  .orElseThrow(
                      () ->
                          new QuestionNotFoundException(
                              String.format(MessageConstant.QUESTION_NOT_FOUND, questionId)));
          UserQuestionAnswerEntity temp =
              this.findUserQuestionAnswerByQuestionIdAndAttemptId(
                  questionId, examAttemptEntity.getId());
          UserQuestionAnswerEntity userQuestionAnswerEntity =
              temp != null
                  ? temp
                  : userQuestionAnswerRepository.save(
                      UserQuestionAnswerEntity.builder()
                          .question(questionEntity)
                          .attempt(examAttemptEntity)
                          .createdBy(examAttemptEntity.getStudent().getId())
                          .modifiedBy(examAttemptEntity.getStudent().getId())
                          .build());

          AnswerFileEntity answerFileEntity =
              answerFileRepository.save(
                  AnswerFileEntity.builder()
                      .userQuestionAnswer(userQuestionAnswerEntity)
                      .fileName(fileName)
                      .status(FileStatus.IN_PROGRESS)
                      .createdBy(examAttemptEntity.getStudent().getId())
                      .modifiedBy(examAttemptEntity.getStudent().getId())
                      .build());

          this.uploadFile(submittedFile, answerFileEntity);
        });
  }

  private void uploadFile(MultipartFile multipartFile, AnswerFileEntity answerFileEntity) {
    try {
      String uploadedFileGetInfo =
          gcsService.uploadFile(
              answerFileEntity.getId().toString(),
              multipartFile.getInputStream(),
              multipartFile.getContentType());
      answerFileEntity.setGetFileInfo(uploadedFileGetInfo);
      answerFileEntity.setStatus(FileStatus.SUCCESS);
      answerFileRepository.save(answerFileEntity);
    } catch (Exception e) {
      answerFileEntity.setStatus(FileStatus.ERROR);
      throw new GoogleDriveException(e.getMessage());
    }
  }

  private UserQuestionAnswerEntity findUserQuestionAnswerByQuestionIdAndAttemptId(
      UUID questionId, UUID attemptId) {
    return userQuestionAnswerRepository
        .findByQuestion_IdAndAttempt_Id(questionId, attemptId)
        .orElse(null);
  }

  private Map.Entry<String, String> parseFileName(String fileName) {
    int dotIndex = fileName.lastIndexOf('.');
    String fileNameWithoutExtension = fileName.substring(0, dotIndex);
    int underScoreIndex = fileNameWithoutExtension.lastIndexOf('_');
    if (underScoreIndex == -1) {
      throw new InvalidFileNameException(
          String.format(MessageConstant.INVALID_FILE_NAME, fileName));
    }

    log.info(
        "File name: {}, questionID: {}",
        fileNameWithoutExtension.substring(0, underScoreIndex),
        fileNameWithoutExtension.substring(underScoreIndex + 1));

    return Map.entry(
        fileNameWithoutExtension.substring(0, underScoreIndex),
        fileNameWithoutExtension.substring(underScoreIndex + 1));
  }

  private boolean isValidUserPermission(ExamEntity examEntity, UUID userId) {
    return userCourseRepository
            .findByUser_IdAndCourse_Id(userId, examEntity.getPart().getCourse().getId())
            .orElse(null)
        != null;
  }

  private Map<QuestionEntity, List<AnswerEntity>> createQuestionsAndAnswers(
      ExamEntity examEntity,
      List<BasicQuestionModel<BasicChoiceAnswerModel>> questions,
      UUID teacherId) {
    Map<QuestionEntity, List<AnswerEntity>> questionsWithAnswers = new HashMap<>();

    questions.forEach(
        question -> {
          QuestionEntity questionEntity =
              this.createQuestionOfExam(
                  examEntity,
                  question.getTitle(),
                  question.getDescription(),
                  QuestionType.valueOf(question.getQuestionType()),
                  question.getScore(),
                  teacherId);

          List<AnswerEntity> answerEntities =
              this.createAnswersOfQuestion(questionEntity, question.getChoiceAnswers(), teacherId);

          questionsWithAnswers.put(questionEntity, answerEntities);
        });

    return questionsWithAnswers;
  }

  private List<AnswerEntity> createAnswersOfQuestion(
      QuestionEntity questionEntity, List<BasicChoiceAnswerModel> answers, UUID teacherId) {
    return answerRepository.saveAll(
        answers.stream()
            .map(
                answer -> {
                  AnswerEntity answerEntity =
                      AnswerEntity.builder()
                          .question(questionEntity)
                          .content(answer.getContent())
                          .isCorrect(answer.isCorrect())
                          .build();

                  answerEntity.setCreatedBy(teacherId);
                  answerEntity.setModifiedBy(teacherId);
                  return answerEntity;
                })
            .toList());
  }

  private QuestionEntity createQuestionOfExam(
      ExamEntity examEntity,
      String title,
      String description,
      QuestionType questionType,
      float score,
      UUID teacherId) {
    return questionRepository.save(
        QuestionEntity.builder()
            .exam(examEntity)
            .title(title)
            .description(description)
            .questionType(questionType)
            .score(score)
            .createdBy(teacherId)
            .modifiedBy(teacherId)
            .build());
  }

  private Map<QuestionEntity, List<AnswerEntity>> getAllQuestionDetails(
      List<QuestionEntity> questionEntities) {
    Map<QuestionEntity, List<AnswerEntity>> questionDetails = new HashMap<>();

    questionEntities.forEach(
        questionEntity -> {
          List<AnswerEntity> answerEntities =
              answerRepository.findAllByQuestion_Id(questionEntity.getId());
          questionDetails.put(
              questionEntity,
              answerEntities.stream()
                  .filter(answer -> !answer.isDeleted())
                  .collect(Collectors.toList()));
        });

    return questionDetails;
  }

  private boolean isValidTeacherPermission(ExamEntity examEntity, UUID teacherId) {
    return teacherCourseRepository
            .findByCourse_IdAndTeacher_Id(examEntity.getPart().getCourse().getId(), teacherId)
            .orElse(null)
        != null;
  }

  private ExamEntity modifyExam(
      UUID examId,
      UUID teacherId,
      String title,
      String description,
      LocalDate beginDate,
      LocalDate endDate,
      int timeLimit,
      boolean isPublished,
      float totalScore) {
    ExamEntity examEntity =
        examRepository
            .findById(examId)
            .orElseThrow(() -> new ExamNotFoundException(MessageConstant.EXAM_NOT_FOUND));
    examEntity.setTitle(title);
    examEntity.setDescription(description);
    examEntity.setBeginDate(
        beginDate.atTime(LocalTime.now()).atZone(ZoneId.of("Asia/Ho_Chi_Minh")).toOffsetDateTime());
    examEntity.setEndDate(
        endDate.atTime(LocalTime.now()).atZone(ZoneId.of("Asia/Ho_Chi_Minh")).toOffsetDateTime());
    examEntity.setTimeLimit(timeLimit);
    examEntity.setPublished(isPublished);
    examEntity.setTotalScore(totalScore);
    examEntity.setModifiedBy(teacherId);

    return examRepository.save(examEntity);
  }

  private void deleteQuestionByQuestionId(
      UUID examId, List<UUID> deletedQuestionIds, UUID teacherId) {
    List<QuestionEntity> questionEntities = questionRepository.findAllByExam_Id(examId);

    List<QuestionEntity> deletingQuestions =
        questionEntities.stream()
            .filter(question -> deletedQuestionIds.contains(question.getId()))
            .collect(Collectors.toList());

    if (deletingQuestions.size() != deletedQuestionIds.size()) {
      throw new QuestionDeletedFailException(MessageConstant.QUESTIONS_DELETED_FAILED);
    }

    deletingQuestions.forEach(
        deletingQuestion -> {
          deletingQuestion.setDeleted(true);
          deletingQuestion.setModifiedBy(teacherId);
          this.deleteAnswersByQuestionId(deletingQuestion.getId(), teacherId);
        });

    questionRepository.saveAll(deletingQuestions);
  }

  private void deleteAnswersByQuestionId(UUID questionId, UUID teacherId) {
    List<AnswerEntity> answerEntities = answerRepository.findAllByQuestion_Id(questionId);
    answerEntities.forEach(
        answer -> {
          answer.setDeleted(true);
          answer.setModifiedBy(teacherId);
        });

    answerRepository.saveAll(answerEntities);
  }

  private Map<QuestionEntity, List<AnswerEntity>> modifyQuestionByModifiedQuestionModel(
      List<BasicModifiedQuestionModel> modifiedQuestions, UUID examId, UUID teacherId) {
    List<UUID> modifiedQuestionIds =
        modifiedQuestions.stream().map(BasicModifiedQuestionModel::getQuestionId).toList();
    List<QuestionEntity> questionEntities =
        questionRepository.findAllByQuestionIdsAndExamId(modifiedQuestionIds, examId);
    if (questionEntities.size() != modifiedQuestionIds.size()) {
      throw new QuestionModifiedFailException(MessageConstant.QUESTIONS_MODIFIED_FAILED);
    }

    Map<QuestionEntity, List<AnswerEntity>> addedAnswersInQuestion = new HashMap<>();

    questionEntities.forEach(
        questionEntity -> {
          BasicModifiedQuestionModel modifiedQuestionModel =
              modifiedQuestions.stream()
                  .filter(model -> model.getQuestionId().equals(questionEntity.getId()))
                  .findFirst()
                  .orElse(null);

          assert modifiedQuestionModel != null;

          questionEntity.setTitle(modifiedQuestionModel.getTitle());
          questionEntity.setDescription(modifiedQuestionModel.getDescription());
          questionEntity.setQuestionType(
              QuestionType.valueOf(modifiedQuestionModel.getQuestionType()));
          questionEntity.setScore(modifiedQuestionModel.getScore());
          questionEntity.setModifiedBy(teacherId);

          this.deleteAnswersOfQuestion(
              modifiedQuestionModel.getDeletedAnswerIds(), questionEntity.getId(), teacherId);
          List<AnswerEntity> answerEntities =
              this.createAnswersOfQuestion(
                  questionEntity, modifiedQuestionModel.getAddAnswers(), teacherId);
          addedAnswersInQuestion.put(questionEntity, answerEntities);
          this.modifyAnswersOfQuestion(
              modifiedQuestionModel.getModifiedAnswers(), questionEntity.getId(), teacherId);
        });

    questionRepository.saveAll(questionEntities);

    return addedAnswersInQuestion;
  }

  private void deleteAnswersOfQuestion(
      List<UUID> deletedAnswerIds, UUID questionId, UUID teacherId) {
    List<AnswerEntity> deletingAnswers =
        answerRepository.findAllByQuestion_Id(questionId).stream()
            .filter(answerEntity -> deletedAnswerIds.contains(answerEntity.getId()))
            .toList();

    deletingAnswers.forEach(
        deletingAnswer -> {
          deletingAnswer.setDeleted(true);
          deletingAnswer.setModifiedBy(teacherId);
        });

    answerRepository.saveAll(deletingAnswers);
  }

  private void modifyAnswersOfQuestion(
      List<BasicModifiedChoiceAnswerModel> modifiedAnswers, UUID questionId, UUID teacherId) {
    List<UUID> modifiedAnswerIds =
        modifiedAnswers.stream().map(BasicModifiedChoiceAnswerModel::getAnswerId).toList();
    List<AnswerEntity> modifyingAnswers =
        answerRepository.findAllByQuestion_Id(questionId).stream()
            .filter(answerEntity -> modifiedAnswerIds.contains(answerEntity.getId()))
            .toList();

    if (modifyingAnswers.size() != modifiedAnswerIds.size()) {
      throw new AnswerModifiedFailException(MessageConstant.ANSWERS_MODIFIED_FAILED);
    }

    modifyingAnswers.forEach(
        answerEntity -> {
          BasicModifiedChoiceAnswerModel modifyAnswerModel =
              modifiedAnswers.stream()
                  .filter(model -> model.getAnswerId().equals(answerEntity.getId()))
                  .findFirst()
                  .orElse(null);

          assert modifyAnswerModel != null;

          answerEntity.setModifiedBy(teacherId);
          answerEntity.setContent(modifyAnswerModel.getContent());
          answerEntity.setIsCorrect(modifyAnswerModel.isCorrect());
        });

    answerRepository.saveAll(modifyingAnswers);
  }
}
