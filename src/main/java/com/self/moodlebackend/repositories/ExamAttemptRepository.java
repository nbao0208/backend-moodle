package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.ExamAttemptEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ExamAttemptRepository extends JpaRepository<ExamAttemptEntity, UUID> {
  Optional<ExamAttemptEntity> findByExam_IdAndStudent_Id(UUID exam_Id, UUID student_Id);

  List<ExamAttemptEntity> findAllByExam_Id(UUID exam_Id);

  @Query(
      value =
          "select ea from ExamAttemptEntity ea where ea.exam.part.course.id = :course_id and ea.student.id = :student_id")
  List<ExamAttemptEntity> findAllByCourseId(
      @Param(value = "course_id") UUID courseId, @Param(value = "student_id") UUID studentId);

  @Query(
      value =
          "select ea from ExamAttemptEntity ea where ea.exam.part.course.id =:course_id and ea.student.id = :student_id",
      countQuery =
          "select count(ea) from ExamAttemptEntity ea where ea.exam.part.course.id =:course_id and ea.student.id = :student_id")
  Page<ExamAttemptEntity> findAllByCourseIdAndStudentId(
      @Param(value = "course_id") UUID courseId,
      @Param(value = "student_id") UUID studentId,
      Pageable pageable);
}
