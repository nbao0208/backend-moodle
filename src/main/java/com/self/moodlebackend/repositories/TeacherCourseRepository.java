package com.self.moodlebackend.repositories;

import com.self.moodlebackend.dao.projection.TeacherCourseProjection;
import com.self.moodlebackend.entities.TeacherCourseEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TeacherCourseRepository extends JpaRepository<TeacherCourseEntity, UUID> {

  @Query(
      value =
          "select tc.course.id as courseId,"
              + "tc.course.name as courseName,"
              + "tc.course.maxStudents as maxStudents,"
              + "tc.course.studyingStudents as studyingStudents,"
              + "string_agg(tc.teacher.fullName, ', ') as assignedTeachers,"
              + "string_agg(cast(tc.teacher.id as string), ',') as assignedTeacherIds "
              + "from TeacherCourseEntity tc "
              + "where tc.isDeleted = false and tc.course.isDeleted = false "
              + "group by tc.course.id, tc.course.name, tc.course.maxStudents, tc.course.studyingStudents",
      countQuery =
          "select count(distinct tc.course.id) from TeacherCourseEntity tc where tc.isDeleted = false")
  Page<TeacherCourseProjection> findAllTeacherCourseActive(Pageable pageable);

  List<TeacherCourseEntity> findAllByCourse_Id(UUID courseId);

  @Query(
      value =
          "select tc from TeacherCourseEntity tc where tc.course.id = :course_id and tc.teacher.id = :teacher_id and tc.isDeleted = false")
  Optional<TeacherCourseEntity> findByCourse_IdAndTeacher_Id(
      @Param(value = "course_id") UUID courseId, @Param(value = "teacher_id") UUID teacherId);
}
