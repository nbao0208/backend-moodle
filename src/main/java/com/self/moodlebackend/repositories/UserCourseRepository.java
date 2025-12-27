package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.UserCourseEntity;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserCourseRepository extends JpaRepository<UserCourseEntity, UUID> {
  @Transactional
  Page<UserCourseEntity> findAllByUser_Id(UUID userId, Pageable pageable);

  @Transactional
  List<UserCourseEntity> findAllByUser_Id(UUID userId);

  @Query(
      value =
          "select uc from UserCourseEntity uc where uc.user.id = :user_id and uc.course.id = :course_id and uc.isDeleted=false")
  Optional<UserCourseEntity> findByUser_IdAndCourse_Id(
      @Param(value = "user_id") UUID userId, @Param(value = "course_id") UUID courseId);

  @Query(
      value =
          "select uc from UserCourseEntity uc where uc.course.id = :course_id and uc.isDeleted != true",
      countQuery =
          "select count(uc) from UserCourseEntity uc where uc.course.id = :course_id and uc.isDeleted != true")
  Page<UserCourseEntity> findByCourseId(
      @Param(value = "course_id") UUID courseId, Pageable pageable);

  @Query(
      value =
          "select uc from UserCourseEntity uc where uc.user.id = :user_id and uc.isDeleted != true",
      countQuery =
          "select count(uc) from UserCourseEntity uc where uc.user.id = :user_id and uc.isDeleted != true")
  Page<UserCourseEntity> findByUserId(@Param(value = "user_id") UUID userId, Pageable pageable);
}
