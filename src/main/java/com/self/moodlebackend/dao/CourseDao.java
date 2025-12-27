package com.self.moodlebackend.dao;

import com.self.moodlebackend.dao.projection.TeacherCourseProjection;
import com.self.moodlebackend.entities.CourseEntity;
import com.self.moodlebackend.entities.ExamAttemptEntity;
import com.self.moodlebackend.entities.TeacherCourseEntity;
import com.self.moodlebackend.entities.UserCourseEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;

public interface CourseDao {
  Page<TeacherCourseProjection> getAllCourses(int page, int size);

  Page<UserCourseEntity> getCoursesUserAttempt(UUID userId, int page, int size);

  List<TeacherCourseEntity> getAllTeacherCoursesByCourseId(UUID courseId);

  CourseEntity createCourse(UUID teacherCreateId, String name, int maxStudents);

  CourseEntity updateCourse(
      UUID courseId,
      UUID teacherUpdateId,
      List<UUID> extraTeacherIds,
      List<UUID> deletedTeacherIds,
      String name,
      int maxStudents);

  UserCourseEntity registerCourse(UUID userId, UUID courseId);

  void deleteCourse(UUID courseId, UUID teacherId);

  Page<ExamAttemptEntity> getStudentGradeInCourse(
      UUID studentId, UUID courseId, int page, int size);

  void disenrollCourse(UUID studentId, UUID courseId);

  Page<UserCourseEntity> getCourseParticipants(UUID courseId, int page, int size);
}
