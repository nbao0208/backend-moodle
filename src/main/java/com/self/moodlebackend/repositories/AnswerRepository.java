package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.AnswerEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AnswerRepository extends JpaRepository<AnswerEntity, UUID> {
  List<AnswerEntity> findAllByQuestion_Id(UUID questionId);

  @Query(value = "select ans from AnswerEntity ans where ans.id in (:answer_ids)")
  List<AnswerEntity> findAllByAnswerIds(@Param(value = "answer_ids") List<UUID> answerIds);
}
