package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.AnswerFileEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerFileRepository extends JpaRepository<AnswerFileEntity, UUID> {
  List<AnswerFileEntity> findAllByUserQuestionAnswer_Id(UUID userQuestionAnswerId);
}
