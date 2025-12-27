package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.QuestionEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface QuestionRepository extends JpaRepository<QuestionEntity, UUID> {
  List<QuestionEntity> findAllByExam_Id(UUID examId);

  @Query(
      value =
          "select q from QuestionEntity q where q.id in (:question_ids) and q.exam.id = :exam_id")
  List<QuestionEntity> findAllByQuestionIdsAndExamId(
      @Param(value = "question_ids") List<UUID> questionIds, @Param(value = "exam_id") UUID examId);
}
