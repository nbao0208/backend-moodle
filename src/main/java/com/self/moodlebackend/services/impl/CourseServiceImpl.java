package com.self.moodlebackend.services.impl;

import com.self.moodlebackend.dto.CourseDto;
import com.self.moodlebackend.models.course.BasicCourseModel;
import com.self.moodlebackend.models.course.BasicParticipantModel;
import com.self.moodlebackend.models.course.BasicStudentCourseGradeModel;
import com.self.moodlebackend.models.requests.course.CreateCourseRequestModel;
import com.self.moodlebackend.models.requests.course.DisenrollCourseRequestModel;
import com.self.moodlebackend.models.requests.course.RegisterCourseRequestModel;
import com.self.moodlebackend.models.requests.course.UpdateCourseRequestModel;
import com.self.moodlebackend.models.responses.PagingResponse;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.course.CreateCourseResponseModel;
import com.self.moodlebackend.models.responses.course.DisenrollCourseResponseModel;
import com.self.moodlebackend.models.responses.course.RegisterCourseResponseModel;
import com.self.moodlebackend.models.responses.course.UpdateCourseResponseModel;
import com.self.moodlebackend.services.CourseService;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
  private final CourseDto courseDto;

  @Override
  public Response<PagingResponse<BasicCourseModel>> getAllCourses(int page, int size) {
    return Response.<PagingResponse<BasicCourseModel>>builder()
        .id(UUID.randomUUID().toString())
        .data(courseDto.getAllCourses(page, size))
        .build();
  }

  @Override
  public Response<PagingResponse<BasicCourseModel>> getCoursesUserAttempt(
      UUID userId, int page, int size) {
    return Response.<PagingResponse<BasicCourseModel>>builder()
        .id(UUID.randomUUID().toString())
        .data(courseDto.getCoursesUserAttempt(userId, page, size))
        .build();
  }

  @Override
  public Response<CreateCourseResponseModel> createCourse(CreateCourseRequestModel request) {
    return Response.<CreateCourseResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(courseDto.createCourse(request))
        .build();
  }

  @Override
  public Response<UpdateCourseResponseModel> updateCourse(UpdateCourseRequestModel request) {
    return Response.<UpdateCourseResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(courseDto.updateCourse(request))
        .build();
  }

  @Override
  public Response<RegisterCourseResponseModel> registerCourse(RegisterCourseRequestModel request) {
    return Response.<RegisterCourseResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(courseDto.registerCourse(request))
        .build();
  }

  @Override
  public Response<String> deleteCourse(UUID courseId, UUID teacherId) {
    return Response.<String>builder()
        .id(UUID.randomUUID().toString())
        .data(courseDto.deleteCourse(courseId, teacherId))
        .build();
  }

  @Override
  public Response<PagingResponse<BasicStudentCourseGradeModel>> getStudentGradeInCourse(
      UUID studentId, UUID courseId, int page, int size) {
    return Response.<PagingResponse<BasicStudentCourseGradeModel>>builder()
        .id(UUID.randomUUID().toString())
        .data(courseDto.getStudentGradeInCourse(studentId, courseId, page, size))
        .build();
  }

  @Override
  public Response<DisenrollCourseResponseModel> disenrollCourse(
      DisenrollCourseRequestModel request) {
    return Response.<DisenrollCourseResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(courseDto.disenrollCourse(request))
        .build();
  }

  @Override
  public Response<PagingResponse<BasicParticipantModel>> getCourseParticipants(
      UUID courseId, int page, int size) {
    return Response.<PagingResponse<BasicParticipantModel>>builder()
        .id(UUID.randomUUID().toString())
        .data(courseDto.getCourseParticipants(courseId, page, size))
        .build();
  }
}
