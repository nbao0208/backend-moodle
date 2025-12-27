package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.UserQuestionAnswerEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserQuestionAnswerRepository
    extends JpaRepository<UserQuestionAnswerEntity, UUID> {
  Optional<UserQuestionAnswerEntity> findByQuestion_IdAndAttempt_Id(
      UUID questionId, UUID attemptId);

  @Query(
      value =
          "select uqa from UserQuestionAnswerEntity uqa where uqa.attempt.id = :attempt_id and uqa.question.id in (:question_ids)")
  List<UserQuestionAnswerEntity> findAllQuestionsByAttemptIdAndQuestionIds(
      @Param(value = "attempt_id") UUID attemptId,
      @Param(value = "question_ids") List<UUID> questionsIds);

  List<UserQuestionAnswerEntity> findAllByAttempt_Id(UUID attemptId);
}
