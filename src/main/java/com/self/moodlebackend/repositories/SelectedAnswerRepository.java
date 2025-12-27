package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.SelectedAnswerEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SelectedAnswerRepository extends JpaRepository<SelectedAnswerEntity, UUID> {
  List<SelectedAnswerEntity> findAllByUserQuestionAnswer_Id(UUID userQuestionAnswerId);
}
