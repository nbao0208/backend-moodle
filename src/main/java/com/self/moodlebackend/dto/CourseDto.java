package com.self.moodlebackend.dto;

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
import java.util.UUID;

public interface CourseDto {
  PagingResponse<BasicCourseModel> getAllCourses(int page, int size);

  PagingResponse<BasicCourseModel> getCoursesUserAttempt(UUID userId, int page, int size);

  CreateCourseResponseModel createCourse(CreateCourseRequestModel request);

  UpdateCourseResponseModel updateCourse(UpdateCourseRequestModel request);

  RegisterCourseResponseModel registerCourse(RegisterCourseRequestModel request);

  String deleteCourse(UUID courseId, UUID teacherId);

  PagingResponse<BasicStudentCourseGradeModel> getStudentGradeInCourse(
      UUID studentId, UUID courseId, int page, int size);

  DisenrollCourseResponseModel disenrollCourse(DisenrollCourseRequestModel request);

  PagingResponse<BasicParticipantModel> getCourseParticipants(UUID courseId, int page, int size);
}
