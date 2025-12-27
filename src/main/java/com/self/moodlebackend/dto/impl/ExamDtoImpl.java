package com.self.moodlebackend.dto.impl;

import com.self.moodlebackend.dao.ExamDao;
import com.self.moodlebackend.dto.ExamDto;
import com.self.moodlebackend.entities.*;
import com.self.moodlebackend.exceptions.drives.GoogleDriveException;
import com.self.moodlebackend.models.exam.*;
import com.self.moodlebackend.models.requests.exam.*;
import com.self.moodlebackend.models.responses.exam.*;
import com.self.moodlebackend.services.FileUploader;
import com.self.moodlebackend.shared.enums.QuestionType;
import java.util.*;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class ExamDtoImpl implements ExamDto {
  private final ExamDao examDao;
  private final FileUploader googleDriveServiceVer2;
  private final FileUploader gcsService;

  @Override
  public CreateExamResponseModel createExam(CreateExamRequestModel request) {
    Map.Entry<ExamEntity, Map<QuestionEntity, List<AnswerEntity>>> exam =
        examDao.createExam(
            request.getPartId(),
            request.getTeacherId(),
            request.getTitle(),
            request.getDescription(),
            request.getBeginDate(),
            request.getEndDate(),
            request.getTimeLimit(),
            request.isPublished(),
            request.isHomework(),
            request.getTotalScore(),
            request.getQuestions());

    return CreateExamResponseModel.builder()
        .examId(exam.getKey().getId())
        .questionAndAnswerIds(this.parseQuestionsUUID(exam.getValue()))
        .build();
  }

  @Override
  public GetExamResponseModel<Map.Entry<UUID, BasicChoiceAnswerModel>> viewExam(
      GetExamRequestModel request) {
    Map.Entry<ExamEntity, Map<QuestionEntity, List<AnswerEntity>>> exam =
        examDao.viewExam(request.getExamId(), request.getUserId());

    return GetExamResponseModel.<Map.Entry<UUID, BasicChoiceAnswerModel>>builder()
        .title(exam.getKey().getTitle())
        .description(exam.getKey().getDescription())
        .beginDate(exam.getKey().getBeginDate().toLocalDate())
        .endDate(exam.getKey().getEndDate().toLocalDate())
        .timeLimit(exam.getKey().getTimeLimit())
        .isPublished(exam.getKey().isPublished())
        .totalScore(exam.getKey().getTotalScore())
        .questions(this.parseQuestions(exam.getValue()))
        .build();
  }

  @Override
  public UpdateExamResponseModel updateExam(UpdateExamRequestModel request) {
    Map.Entry<ExamEntity, Map<QuestionEntity, List<AnswerEntity>>> modifiedExam =
        examDao.updateExam(
            request.getExamId(),
            request.getTeacherId(),
            request.getTitle(),
            request.getDescription(),
            request.getBeginDate(),
            request.getEndDate(),
            request.getTimeLimit(),
            request.isPublished(),
            request.getTotalScore(),
            request.getDeletedQuestionIds(),
            request.getAddQuestions(),
            request.getModifiedQuestions());

    return UpdateExamResponseModel.builder()
        .examId(modifiedExam.getKey().getId())
        .addedQuestionAndAnswerIds(this.parseQuestionsUUID(modifiedExam.getValue()))
        .build();
  }

  @Override
  public GetExamResponseModel<Map.Entry<UUID, String>> attemptExam(GetExamRequestModel request) {
    Map.Entry<ExamEntity, Map<QuestionEntity, List<AnswerEntity>>> exam =
        examDao.attemptExam(request.getExamId(), request.getUserId());

    return GetExamResponseModel.<Map.Entry<UUID, String>>builder()
        .title(exam.getKey().getTitle())
        .description(exam.getKey().getDescription())
        .beginDate(exam.getKey().getBeginDate().toLocalDate())
        .endDate(exam.getKey().getEndDate().toLocalDate())
        .timeLimit(exam.getKey().getTimeLimit())
        .isPublished(exam.getKey().isPublished())
        .totalScore(exam.getKey().getTotalScore())
        .questions(this.parseAttemptQuestions(exam.getValue()))
        .build();
  }

  @Override
  public SubmitExamResponseModel submitExam(
      List<MultipartFile> submittedFiles, SubmitExamRequestModel request) {
    ExamAttemptEntity examAttemptEntity =
        examDao.submitExam(
            submittedFiles,
            request.getStudentId(),
            request.getExamId(),
            request.getQuestionsAnswered());

    return SubmitExamResponseModel.builder().message(examAttemptEntity.getStatus().name()).build();
  }

  @Override
  public MarkExamResponseModel markExam(MarkExamRequestModel request) {
    ExamAttemptEntity examAttemptEntity =
        examDao.markExam(
            request.getTeacherId(),
            request.getStudentId(),
            request.getExamId(),
            request.getMarkedQuestions(),
            request.getTeacherComment());

    return MarkExamResponseModel.builder()
        .isMarked(true)
        .studentName(examAttemptEntity.getStudent().getFullName())
        .studentFinalResult(examAttemptEntity.getFinalScore())
        .build();
  }

  @Override
  public GetAllExamAssignmentsResponseModel getAllExamAssignments(
      GetAllExamAssignmentsRequestModel request) {
    List<ExamAttemptEntity> examAttemptEntities =
        examDao.getAllExamAssignments(request.getTeacherId(), request.getExamId());
    List<BasicExamAssignmentModel> studentAssignments =
        examAttemptEntities.stream()
            .map(
                examAttemptEntity ->
                    BasicExamAssignmentModel.builder()
                        .examAttemptId(examAttemptEntity.getId())
                        .studentName(examAttemptEntity.getStudent().getFullName())
                        .status(examAttemptEntity.getStatus().name())
                        .score(examAttemptEntity.getFinalScore())
                        .build())
            .toList();

    return GetAllExamAssignmentsResponseModel.builder()
        .studentAssignments(studentAssignments)
        .build();
  }

  @Override
  public GetStudentDetailAssignmentResponseModel getStudentDetailAssignment(
      UUID examAttemptId, UUID teacherId) {
    Map.Entry<ExamAttemptEntity, List<UserQuestionAnswerEntity>> studentDetailAssignment =
        examDao.getStudentDetailAssignment(examAttemptId, teacherId);
    return GetStudentDetailAssignmentResponseModel.builder()
        .studentId(studentDetailAssignment.getKey().getStudent().getId())
        .examId(studentDetailAssignment.getKey().getExam().getId())
        .examTitle(studentDetailAssignment.getKey().getExam().getTitle())
        .examDescription(studentDetailAssignment.getKey().getExam().getDescription())
        .detailQuestionAssignments(this.parseUserQuestionAnswer(studentDetailAssignment.getValue()))
        .build();
  }

  @Override
  public GetDetailResultResponseModel getDetailResult(GetDetailResultRequestModel request) {
    Map.Entry<ExamAttemptEntity, List<UserQuestionAnswerEntity>> detailResult =
        examDao.getDetailResult(request.getStudentId(), request.getExamId());
    return GetDetailResultResponseModel.builder()
        .title(detailResult.getKey().getExam().getTitle())
        .description(detailResult.getKey().getExam().getDescription())
        .finalScore(detailResult.getKey().getFinalScore())
        .teacherComment(detailResult.getKey().getTeacherComment())
        .questions(
            this.parseUserQuestionAnswerToBasicShowResultQuestionModel(detailResult.getValue()))
        .build();
  }

  @Override
  public String deleteExam(UUID examId, UUID teacherId) {
    examDao.deleteExam(examId, teacherId);
    return "Deleted Exam";
  }

  @Override
  public Boolean modifyAssignment(
      ModifyAssignmentRequestModel request, List<MultipartFile> updatedFiles) {
    return examDao.modifyAssignment(
        request.getStudentId(),
        request.getExamId(),
        request.getUpdatedFileQuestions(),
        request.getUpdateQuestions(),
        updatedFiles);
  }

  private List<BasicShowResultQuestionModel> parseUserQuestionAnswerToBasicShowResultQuestionModel(
      List<UserQuestionAnswerEntity> questions) {
    return questions.stream()
        .map(
            question -> {
              if (question.getQuestion().getQuestionType().equals(QuestionType.ESSAY)) {
                return BasicShowResultQuestionModel.builder()
                    .questionId(question.getQuestion().getId())
                    .title(question.getQuestion().getTitle())
                    .description(question.getQuestion().getDescription())
                    .questionType(question.getQuestion().getQuestionType().name())
                    .score(question.getQuestion().getScore())
                    .studentScore(question.getScore())
                    .content(question.getAnswerContent())
                    .teacherFeedback(question.getTeacherFeedback())
                    .build();
              }
              if (question.getQuestion().getQuestionType().equals(QuestionType.FILES)) {
                return BasicShowResultQuestionModel.builder()
                    .questionId(question.getQuestion().getId())
                    .title(question.getQuestion().getTitle())
                    .description(question.getQuestion().getDescription())
                    .questionType(question.getQuestion().getQuestionType().name())
                    .score(question.getQuestion().getScore())
                    .studentScore(question.getScore())
                    .fileUrls(
                        this.getUrlsFromFiles(
                            examDao.getAllAnswerFilesOfUserQuestionAnswer(question)))
                    .teacherFeedback(question.getTeacherFeedback())
                    .build();
              }

              return BasicShowResultQuestionModel.builder()
                  .questionId(question.getQuestion().getId())
                  .title(question.getQuestion().getTitle())
                  .description(question.getQuestion().getDescription())
                  .questionType(question.getQuestion().getQuestionType().name())
                  .score(question.getQuestion().getScore())
                  .studentScore(question.getScore())
                  .teacherFeedback(question.getTeacherFeedback())
                  .answers(
                      this.parseAnswersToBasicShowResultAnswerModel(
                          examDao.getAllAnswersOfQuestion(question.getQuestion().getId()),
                          examDao.getAllSelectedAnswersOfUserQuestionAnswer(question).stream()
                              .filter(selectedAnswer -> !selectedAnswer.isDeleted())
                              .map(SelectedAnswerEntity::getAnswer)
                              .toList()))
                  .build();
            })
        .toList();
  }

  private List<BasicShowResultAnswerModel> parseAnswersToBasicShowResultAnswerModel(
      List<AnswerEntity> answers, List<AnswerEntity> selectedAnswers) {
    return answers.stream()
        .map(
            answer -> {
              if (selectedAnswers.contains(answer)) {
                return BasicShowResultAnswerModel.builder()
                    .answerId(answer.getId())
                    .content(answer.getContent())
                    .isCorrect(answer.getIsCorrect())
                    .isSelected(true)
                    .build();
              }
              return BasicShowResultAnswerModel.builder()
                  .answerId(answer.getId())
                  .content(answer.getContent())
                  .isCorrect(answer.getIsCorrect())
                  .isSelected(false)
                  .build();
            })
        .toList();
  }

  private List<BasicDetailQuestionAssignmentModel> parseUserQuestionAnswer(
      List<UserQuestionAnswerEntity> userQuestionAnswerEntities) {
    return userQuestionAnswerEntities.stream()
        .map(
            userQuestionAnswerEntity -> {
              if (userQuestionAnswerEntity
                  .getQuestion()
                  .getQuestionType()
                  .equals(QuestionType.ESSAY)) {
                return BasicDetailQuestionAssignmentModel.builder()
                    .questionId(userQuestionAnswerEntity.getQuestion().getId())
                    .questionTitle(userQuestionAnswerEntity.getQuestion().getTitle())
                    .questionDescription(userQuestionAnswerEntity.getQuestion().getDescription())
                    .questionType(userQuestionAnswerEntity.getQuestion().getQuestionType().name())
                    .questionScore(userQuestionAnswerEntity.getQuestion().getScore())
                    .userScore(
                        userQuestionAnswerEntity.getScore() == null
                            ? 0
                            : userQuestionAnswerEntity.getScore())
                    .questionAnswerContent(userQuestionAnswerEntity.getAnswerContent())
                    .build();
              }
              if (userQuestionAnswerEntity
                  .getQuestion()
                  .getQuestionType()
                  .equals(QuestionType.FILES)) {
                List<AnswerFileEntity> answerFileEntities =
                    examDao.getAllAnswerFilesOfUserQuestionAnswer(userQuestionAnswerEntity);
                return BasicDetailQuestionAssignmentModel.builder()
                    .questionId(userQuestionAnswerEntity.getQuestion().getId())
                    .questionTitle(userQuestionAnswerEntity.getQuestion().getTitle())
                    .questionDescription(userQuestionAnswerEntity.getQuestion().getDescription())
                    .questionType(userQuestionAnswerEntity.getQuestion().getQuestionType().name())
                    .questionScore(userQuestionAnswerEntity.getQuestion().getScore())
                    .userScore(
                        userQuestionAnswerEntity.getScore() == null
                            ? 0
                            : userQuestionAnswerEntity.getScore())
                    .questionAnswerContent(userQuestionAnswerEntity.getAnswerContent())
                    .answerFileUrls(this.getUrlsFromFiles(answerFileEntities))
                    .build();
              }
              List<SelectedAnswerEntity> selectedAnswerEntities =
                  examDao.getAllSelectedAnswersOfUserQuestionAnswer(userQuestionAnswerEntity);
              List<AnswerEntity> answerEntities =
                  examDao.getAllAnswersOfQuestion(userQuestionAnswerEntity.getQuestion().getId());
              return BasicDetailQuestionAssignmentModel.builder()
                  .questionId(userQuestionAnswerEntity.getQuestion().getId())
                  .questionTitle(userQuestionAnswerEntity.getQuestion().getTitle())
                  .questionDescription(userQuestionAnswerEntity.getQuestion().getDescription())
                  .questionType(userQuestionAnswerEntity.getQuestion().getQuestionType().name())
                  .questionScore(userQuestionAnswerEntity.getQuestion().getScore())
                  .userScore(
                      userQuestionAnswerEntity.getScore() == null
                          ? 0
                          : userQuestionAnswerEntity.getScore())
                  .questionAnswerContent(userQuestionAnswerEntity.getAnswerContent())
                  .userChoicesAnswers(
                      this.parseFromAnswerEntity(
                          selectedAnswerEntities.stream()
                              .map(SelectedAnswerEntity::getAnswer)
                              .toList()))
                  .choiceAnswers(this.parseFromAnswerEntity(answerEntities))
                  .build();
            })
        .toList();
  }

  private List<BasicChoiceAnswerModel> parseFromAnswerEntity(List<AnswerEntity> answerEntities) {
    return answerEntities.stream()
        .map(
            answerEntity ->
                BasicChoiceAnswerModel.builder()
                    .content(answerEntity.getContent())
                    .isCorrect(answerEntity.getIsCorrect())
                    .build())
        .toList();
  }

  private List<String> getUrlsFromFiles(List<AnswerFileEntity> answerFileEntities) {
    return answerFileEntities.stream()
        .map(
            answerFileEntity -> {
              try {
                return gcsService.getFile(answerFileEntity.getGetFileInfo());
              } catch (Exception e) {
                throw new GoogleDriveException(e.getMessage());
              }
            })
        .toList();
  }

  private Map<UUID, List<UUID>> parseQuestionsUUID(
      Map<QuestionEntity, List<AnswerEntity>> questions) {
    Map<UUID, List<UUID>> parsedUUID = new HashMap<>();
    questions.forEach(
        (question, answers) ->
            parsedUUID.put(question.getId(), answers.stream().map(AnswerEntity::getId).toList()));

    return parsedUUID;
  }

  private List<BasicQuestionModel<Map.Entry<UUID, BasicChoiceAnswerModel>>> parseQuestions(
      Map<QuestionEntity, List<AnswerEntity>> questions) {
    List<BasicQuestionModel<Map.Entry<UUID, BasicChoiceAnswerModel>>> parsedQuestions =
        new ArrayList<>();
    questions.forEach(
        (question, answers) -> {
          List<Map.Entry<UUID, BasicChoiceAnswerModel>> choiceAnswers =
              answers.stream()
                  .map(
                      answer ->
                          Map.entry(
                              answer.getId(),
                              BasicChoiceAnswerModel.builder()
                                  .content(answer.getContent())
                                  .isCorrect(answer.getIsCorrect())
                                  .build()))
                  .collect(Collectors.toList());
          Collections.shuffle(choiceAnswers);
          parsedQuestions.add(
              BasicQuestionModel.<Map.Entry<UUID, BasicChoiceAnswerModel>>builder()
                  .questionId(question.getId())
                  .title(question.getTitle())
                  .description(question.getDescription())
                  .questionType(question.getQuestionType().name())
                  .score(question.getScore())
                  .choiceAnswers(choiceAnswers)
                  .build());
        });

    return parsedQuestions;
  }

  private List<BasicQuestionModel<Map.Entry<UUID, String>>> parseAttemptQuestions(
      Map<QuestionEntity, List<AnswerEntity>> questions) {
    List<BasicQuestionModel<Map.Entry<UUID, String>>> parsedQuestions = new ArrayList<>();
    questions.forEach(
        (question, answers) -> {
          List<Map.Entry<UUID, String>> attemptChoiceAnswers =
              answers.stream()
                  .map(answer -> Map.entry(answer.getId(), answer.getContent()))
                  .collect(Collectors.toList());

          Collections.shuffle(attemptChoiceAnswers);

          parsedQuestions.add(
              BasicQuestionModel.<Map.Entry<UUID, String>>builder()
                  .questionId(question.getId())
                  .title(question.getTitle())
                  .description(question.getDescription())
                  .questionType(question.getQuestionType().name())
                  .score(question.getScore())
                  .choiceAnswers(attemptChoiceAnswers)
                  .build());
        });

    return parsedQuestions;
  }
}
