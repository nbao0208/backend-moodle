package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.ExamEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ExamRepository extends JpaRepository<ExamEntity, UUID> {
  List<ExamEntity> findAllByPart_Id(UUID partId);

  @Query(value = "select e from ExamEntity e where e.part.course.id =:course_id")
  List<ExamEntity> findAllByCourseId(@Param(value = "course_id") UUID courseId);
}
