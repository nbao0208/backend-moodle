package com.self.moodlebackend.services;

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
import java.util.UUID;

public interface CourseService {
  Response<PagingResponse<BasicCourseModel>> getAllCourses(int page, int size);

  Response<PagingResponse<BasicCourseModel>> getCoursesUserAttempt(UUID userId, int page, int size);

  Response<CreateCourseResponseModel> createCourse(CreateCourseRequestModel request);

  Response<UpdateCourseResponseModel> updateCourse(UpdateCourseRequestModel request);

  Response<RegisterCourseResponseModel> registerCourse(RegisterCourseRequestModel request);

  Response<String> deleteCourse(UUID courseId, UUID teacherId);

  Response<PagingResponse<BasicStudentCourseGradeModel>> getStudentGradeInCourse(
      UUID studentId, UUID courseId, int page, int size);

  Response<DisenrollCourseResponseModel> disenrollCourse(DisenrollCourseRequestModel request);

  Response<PagingResponse<BasicParticipantModel>> getCourseParticipants(
      UUID courseId, int page, int size);
}
