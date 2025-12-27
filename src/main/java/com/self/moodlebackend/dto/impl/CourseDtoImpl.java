package com.self.moodlebackend.dto.impl;

import com.self.moodlebackend.dao.CourseDao;
import com.self.moodlebackend.dao.projection.TeacherCourseProjection;
import com.self.moodlebackend.dto.CourseDto;
import com.self.moodlebackend.entities.CourseEntity;
import com.self.moodlebackend.entities.ExamAttemptEntity;
import com.self.moodlebackend.entities.UserCourseEntity;
import com.self.moodlebackend.models.course.BasicCourseModel;
import com.self.moodlebackend.models.course.BasicParticipantModel;
import com.self.moodlebackend.models.course.BasicStudentCourseGradeModel;
import com.self.moodlebackend.models.requests.course.CreateCourseRequestModel;
import com.self.moodlebackend.models.requests.course.DisenrollCourseRequestModel;
import com.self.moodlebackend.models.requests.course.RegisterCourseRequestModel;
import com.self.moodlebackend.models.requests.course.UpdateCourseRequestModel;
import com.self.moodlebackend.models.responses.PagingResponse;
import com.self.moodlebackend.models.responses.course.CreateCourseResponseModel;
import com.self.moodlebackend.models.responses.course.DisenrollCourseResponseModel;
import com.self.moodlebackend.models.responses.course.RegisterCourseResponseModel;
import com.self.moodlebackend.models.responses.course.UpdateCourseResponseModel;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CourseDtoImpl implements CourseDto {
  private final CourseDao courseDao;

  @Override
  public PagingResponse<BasicCourseModel> getAllCourses(int page, int size) {
    Page<TeacherCourseProjection> courses = courseDao.getAllCourses(page, size);
    List<BasicCourseModel> basicCourseModels =
        courses.stream()
            .map(
                result ->
                    BasicCourseModel.builder()
                        .id(result.getCourseId())
                        .name(result.getCourseName())
                        .maxStudents(result.getMaxStudents())
                        .studyingStudents(result.getStudyingStudents())
                        .assignedTeachers(List.of(result.getAssignedTeachers()))
                        .assignedTeacherIds(List.of(result.getAssignedTeacherIds()))
                        .build())
            .toList();

    return PagingResponse.<BasicCourseModel>builder()
        .size(courses.getSize())
        .page(courses.getNumber())
        .content(basicCourseModels)
        .totalPages(courses.getTotalPages())
        .totalElements(courses.getTotalElements())
        .isEmpty(courses.isEmpty())
        .build();
  }

  @Override
  public PagingResponse<BasicCourseModel> getCoursesUserAttempt(UUID userId, int page, int size) {
    Page<UserCourseEntity> userCourses = courseDao.getCoursesUserAttempt(userId, page, size);
    List<BasicCourseModel> courseModels =
        userCourses.stream()
            .filter(userCourse -> !userCourse.getCourse().isDeleted() && !userCourse.isDeleted())
            .map(
                course ->
                    BasicCourseModel.builder()
                        .id(course.getCourse().getId())
                        .name(course.getCourse().getName())
                        .maxStudents(course.getCourse().getMaxStudents())
                        .studyingStudents(course.getCourse().getStudyingStudents())
                        .assignedTeachers(
                            courseDao
                                .getAllTeacherCoursesByCourseId(course.getCourse().getId())
                                .stream()
                                .map(
                                    teacherCourseEntity ->
                                        teacherCourseEntity.getTeacher().getFullName())
                                .toList())
                        .build())
            .toList();

    return PagingResponse.<BasicCourseModel>builder()
        .size(userCourses.getSize())
        .page(userCourses.getNumber())
        .totalElements(userCourses.getTotalElements())
        .totalPages(userCourses.getTotalPages())
        .content(courseModels)
        .isEmpty(userCourses.isEmpty())
        .build();
  }

  @Override
  public CreateCourseResponseModel createCourse(CreateCourseRequestModel request) {
    CourseEntity courseEntity =
        courseDao.createCourse(
            request.getTeacherCreateId(), request.getName(), request.getMaxStudents());

    return CreateCourseResponseModel.builder().courseId(courseEntity.getId().toString()).build();
  }

  @Override
  public UpdateCourseResponseModel updateCourse(UpdateCourseRequestModel request) {
    CourseEntity courseEntity =
        courseDao.updateCourse(
            request.getCourseId(),
            request.getTeacherUpdateId(),
            request.getExtraTeacherIds(),
            request.getDeletedTeacherIds(),
            request.getName(),
            request.getMaxStudents());

    return UpdateCourseResponseModel.builder().courseId(courseEntity.getId()).build();
  }

  @Override
  public RegisterCourseResponseModel registerCourse(RegisterCourseRequestModel request) {
    UserCourseEntity userCourseEntity =
        courseDao.registerCourse(request.getUserId(), request.getCourseId());

    return RegisterCourseResponseModel.builder()
        .isRegistered(true)
        .courseId(userCourseEntity.getCourse().getId())
        .build();
  }

  @Override
  public String deleteCourse(UUID courseId, UUID teacherId) {
    courseDao.deleteCourse(courseId, teacherId);
    return "Deleted";
  }

  @Override
  public PagingResponse<BasicStudentCourseGradeModel> getStudentGradeInCourse(
      UUID studentId, UUID courseId, int page, int size) {
    Page<ExamAttemptEntity> pageableResult =
        courseDao.getStudentGradeInCourse(studentId, courseId, page, size);
    List<BasicStudentCourseGradeModel> studentCourseGrades =
        pageableResult.stream()
            .map(
                studentCourseGrade ->
                    BasicStudentCourseGradeModel.builder()
                        .examId(studentCourseGrade.getExam().getId())
                        .examTitle(studentCourseGrade.getExam().getTitle())
                        .finalScore(studentCourseGrade.getFinalScore())
                        .teacherFeedback(studentCourseGrade.getTeacherComment())
                        .build())
            .toList();

    return PagingResponse.<BasicStudentCourseGradeModel>builder()
        .size(pageableResult.getSize())
        .page(pageableResult.getNumber())
        .totalPages(pageableResult.getTotalPages())
        .totalElements(pageableResult.getTotalElements())
        .isEmpty(pageableResult.isEmpty())
        .content(studentCourseGrades)
        .build();
  }

  @Override
  public DisenrollCourseResponseModel disenrollCourse(DisenrollCourseRequestModel request) {
    courseDao.disenrollCourse(request.getStudentId(), request.getCourseId());
    return DisenrollCourseResponseModel.builder().success(true).build();
  }

  @Override
  public PagingResponse<BasicParticipantModel> getCourseParticipants(
      UUID courseId, int page, int size) {
    Page<UserCourseEntity> pageResult = courseDao.getCourseParticipants(courseId, page, size);
    List<BasicParticipantModel> participants =
        pageResult.stream()
            .map(
                result ->
                    BasicParticipantModel.builder()
                        .userId(result.getUser().getId())
                        .fullName(result.getUser().getFullName())
                        .status(result.getStatus().name())
                        .finalScore(result.getFinalGrade() != null ? result.getFinalGrade() : 0)
                        .build())
            .toList();

    return PagingResponse.<BasicParticipantModel>builder()
        .page(pageResult.getNumber())
        .size(pageResult.getSize())
        .totalPages(pageResult.getTotalPages())
        .totalElements(pageResult.getTotalElements())
        .isEmpty(pageResult.isEmpty())
        .content(participants)
        .build();
  }
}
