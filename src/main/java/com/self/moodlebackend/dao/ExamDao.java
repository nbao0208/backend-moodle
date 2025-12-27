package com.self.moodlebackend.dao;

import com.self.moodlebackend.entities.*;
import com.self.moodlebackend.models.exam.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.web.multipart.MultipartFile;

public interface ExamDao {
  Map.Entry<ExamEntity, Map<QuestionEntity, List<AnswerEntity>>> createExam(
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
      List<BasicQuestionModel<BasicChoiceAnswerModel>> questions);

  Map.Entry<ExamEntity, Map<QuestionEntity, List<AnswerEntity>>> viewExam(
      UUID examId, UUID teacherId);

  Map.Entry<ExamEntity, Map<QuestionEntity, List<AnswerEntity>>> updateExam(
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
      List<BasicModifiedQuestionModel> modifiedQuestions);

  Map.Entry<ExamEntity, Map<QuestionEntity, List<AnswerEntity>>> attemptExam(
      UUID examId, UUID userId);

  ExamAttemptEntity submitExam(
      List<MultipartFile> submittedFiles,
      UUID studentId,
      UUID examId,
      List<BasicQuestionAnsweredModel> questionsAnswered);

  ExamAttemptEntity markExam(
      UUID teacherId,
      UUID studentId,
      UUID examId,
      List<BasicMarkedQuestionModel> markedQuestions,
      String teacherComment);

  List<ExamAttemptEntity> getAllExamAssignments(UUID teacherId, UUID examId);

  Map.Entry<ExamAttemptEntity, List<UserQuestionAnswerEntity>> getStudentDetailAssignment(
      UUID examAttemptId, UUID teacherId);

  List<SelectedAnswerEntity> getAllSelectedAnswersOfUserQuestionAnswer(
      UserQuestionAnswerEntity userQuestionAnswerEntity);

  List<AnswerFileEntity> getAllAnswerFilesOfUserQuestionAnswer(
      UserQuestionAnswerEntity userQuestionAnswerEntity);

  List<AnswerEntity> getAllAnswersOfQuestion(UUID questionId);

  Map.Entry<ExamAttemptEntity, List<UserQuestionAnswerEntity>> getDetailResult(
      UUID studentId, UUID examId);

  void deleteExam(UUID examId, UUID teacherId);

  boolean modifyAssignment(
      UUID userId,
      UUID examId,
      List<UUID> updatedFileQuestions,
      List<BasicQuestionAnsweredModel> updatedQuestions,
      List<MultipartFile> updatedFiles);
}
