package com.self.moodlebackend.dao.impl;

import com.self.moodlebackend.dao.CourseDao;
import com.self.moodlebackend.dao.projection.TeacherCourseProjection;
import com.self.moodlebackend.entities.*;
import com.self.moodlebackend.exceptions.course.CannotRegisterCourseException;
import com.self.moodlebackend.exceptions.course.CourseNotFoundException;
import com.self.moodlebackend.exceptions.course.TeacherAlreadyInCourseException;
import com.self.moodlebackend.exceptions.user.InvalidTeacherPermissionException;
import com.self.moodlebackend.exceptions.user.InvalidUserPermissionException;
import com.self.moodlebackend.exceptions.user.TeacherNotFoundException;
import com.self.moodlebackend.exceptions.user.UserNotFoundException;
import com.self.moodlebackend.repositories.*;
import com.self.moodlebackend.shared.constants.MessageConstant;
import com.self.moodlebackend.shared.enums.CourseStatus;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseDaoImpl implements CourseDao {
  private final TeacherCourseRepository teacherCourseRepository;
  private final UserCourseRepository userCourseRepository;
  private final CourseRepository courseRepository;
  private final UserRepository userRepository;
  private final UserRoleRepository userRoleRepository;
  private final ExamAttemptRepository examAttemptRepository;

  @Override
  public Page<TeacherCourseProjection> getAllCourses(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return teacherCourseRepository.findAllTeacherCourseActive(pageable);
  }

  @Override
  public Page<UserCourseEntity> getCoursesUserAttempt(UUID userId, int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return userCourseRepository.findAllByUser_Id(userId, pageable);
  }

  public List<TeacherCourseEntity> getAllTeacherCoursesByCourseId(UUID courseId) {
    return teacherCourseRepository.findAllByCourse_Id(courseId);
  }

  @Override
  public CourseEntity createCourse(UUID teacherCreateId, String name, int maxStudents) {
    UserEntity teacher =
        userRepository
            .findById(teacherCreateId)
            .orElseThrow(
                () ->
                    new TeacherNotFoundException(
                        String.format(MessageConstant.TEACHER_NOT_FOUND, teacherCreateId)));

    CourseEntity courseEntity =
        courseRepository.save(
            CourseEntity.builder()
                .name(name)
                .maxStudents(maxStudents)
                .createdBy(teacherCreateId)
                .modifiedBy(teacherCreateId)
                .build());

    teacherCourseRepository.save(
        TeacherCourseEntity.builder()
            .course(courseEntity)
            .teacher(teacher)
            .createdBy(teacherCreateId)
            .modifiedBy(teacherCreateId)
            .build());

    return courseEntity;
  }

  @Override
  public CourseEntity updateCourse(
      UUID courseId,
      UUID teacherUpdateId,
      List<UUID> extraTeacherIds,
      List<UUID> deletedTeacherIds,
      String name,
      int maxStudents) {
    CourseEntity courseEntity =
        courseRepository
            .findById(courseId)
            .orElseThrow(
                () ->
                    new CourseNotFoundException(
                        String.format(MessageConstant.COURSE_NOT_FOUND, courseId)));
    courseEntity.setName(name);
    courseEntity.setMaxStudents(maxStudents);
    courseEntity.setModifiedBy(teacherUpdateId);
    courseRepository.save(courseEntity);

    if (!extraTeacherIds.isEmpty()) {
      this.addExtraTeacherToCourse(courseEntity, extraTeacherIds, teacherUpdateId);
    }

    if (!deletedTeacherIds.isEmpty()) {
      this.deleteTeacherFromCourse(courseEntity, deletedTeacherIds, teacherUpdateId);
    }
    return courseEntity;
  }

  @Override
  public UserCourseEntity registerCourse(UUID userId, UUID courseId) {
    UserEntity userEntity =
        userRepository
            .findById(userId)
            .orElseThrow(() -> new UserNotFoundException(MessageConstant.USER_NOT_FOUND));
    CourseEntity courseEntity =
        courseRepository
            .findById(courseId)
            .orElseThrow(
                () ->
                    new CourseNotFoundException(
                        String.format(MessageConstant.COURSE_NOT_FOUND, courseId)));

    if (!this.isCourseAvailableToRegister(courseEntity)) {
      throw new CannotRegisterCourseException(MessageConstant.CANNOT_REGISTER_COURSE);
    }
    if (userCourseRepository.findByUser_IdAndCourse_Id(userId, courseId).isPresent()) {
      throw new CannotRegisterCourseException(MessageConstant.CANNOT_REGISTER_COURSE);
    }

    courseEntity.setStudyingStudents(courseEntity.getStudyingStudents() + 1);
    courseEntity.setModifiedBy(userId);
    courseRepository.save(courseEntity);

    return userCourseRepository.save(
        UserCourseEntity.builder()
            .user(userEntity)
            .course(courseEntity)
            .status(CourseStatus.IN_PROGRESS)
            .build());
  }

  private boolean isCourseAvailableToRegister(CourseEntity courseEntity) {
    return courseEntity.getStudyingStudents() < courseEntity.getMaxStudents();
  }

  @Override
  public void deleteCourse(UUID courseId, UUID teacherId) {
    CourseEntity courseEntity =
        courseRepository
            .findById(courseId)
            .orElseThrow(
                () ->
                    new CourseNotFoundException(
                        String.format(MessageConstant.COURSE_NOT_FOUND, courseId)));
    courseEntity.setDeleted(true);
    courseEntity.setModifiedBy(teacherId);
    courseRepository.save(courseEntity);
  }

  @Override
  public Page<ExamAttemptEntity> getStudentGradeInCourse(
      UUID studentId, UUID courseId, int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return examAttemptRepository.findAllByCourseIdAndStudentId(courseId, studentId, pageable);
  }

  @Override
  public void disenrollCourse(UUID studentId, UUID courseId) {
    UserCourseEntity userCourseEntity =
        userCourseRepository
            .findByUser_IdAndCourse_Id(studentId, courseId)
            .orElseThrow(
                () -> new InvalidUserPermissionException(MessageConstant.INVALID_USER_PERMISSION));
    if (userCourseEntity.isDeleted()) {
      throw new InvalidUserPermissionException(MessageConstant.INVALID_USER_PERMISSION);
    }
    CourseEntity courseEntity = userCourseEntity.getCourse();
    userCourseEntity.setDeleted(true);
    userCourseEntity.setModifiedBy(studentId);
    courseEntity.setStudyingStudents(courseEntity.getStudyingStudents() - 1);
    courseEntity.setModifiedBy(studentId);
    userCourseRepository.save(userCourseEntity);
    courseRepository.save(courseEntity);
  }

  @Override
  public Page<UserCourseEntity> getCourseParticipants(UUID courseId, int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return userCourseRepository.findByCourseId(courseId, pageable);
  }

  private void addExtraTeacherToCourse(
      CourseEntity courseEntity, List<UUID> extraTeacherIds, UUID updateTeacherId) {
    extraTeacherIds.forEach(
        extraTeacherId -> {
          UserRoleEntity userRoleEntity =
              userRoleRepository
                  .findTeacherById(extraTeacherId)
                  .orElseThrow(
                      () ->
                          new TeacherNotFoundException(
                              String.format(MessageConstant.TEACHER_NOT_FOUND, extraTeacherId)));
          if (!this.isHavingTeacherInCourseInAddExtraTeacher(courseEntity, extraTeacherIds)) {
            throw new TeacherAlreadyInCourseException(MessageConstant.TEACHER_ALREADY_IN_COURSE);
          }
          UserEntity teacher = userRoleEntity.getUser();
          teacherCourseRepository.save(
              TeacherCourseEntity.builder()
                  .course(courseEntity)
                  .teacher(teacher)
                  .createdBy(updateTeacherId)
                  .modifiedBy(updateTeacherId)
                  .build());
        });
  }

  private boolean isHavingTeacherInCourseInAddExtraTeacher(
      CourseEntity courseEntity, List<UUID> extraTeacherIds) {
    extraTeacherIds.forEach(
        extraTeacherId -> {
          if (teacherCourseRepository
              .findByCourse_IdAndTeacher_Id(courseEntity.getId(), extraTeacherId)
              .isPresent()) {
            throw new TeacherAlreadyInCourseException(MessageConstant.TEACHER_ALREADY_IN_COURSE);
          }
        });
    return true;
  }

  private void deleteTeacherFromCourse(
      CourseEntity courseEntity, List<UUID> deletedTeacherIds, UUID updateTeacherId) {
    deletedTeacherIds.forEach(
        deletedTeacherId -> {
          TeacherCourseEntity teacherCourseEntity =
              teacherCourseRepository
                  .findByCourse_IdAndTeacher_Id(courseEntity.getId(), deletedTeacherId)
                  .orElseThrow(
                      () ->
                          new InvalidTeacherPermissionException(
                              MessageConstant.INVALID_TEACHER_PERMISSION));
          teacherCourseEntity.setDeleted(true);
          teacherCourseEntity.setModifiedBy(updateTeacherId);
          teacherCourseRepository.save(teacherCourseEntity);
        });
  }
}
