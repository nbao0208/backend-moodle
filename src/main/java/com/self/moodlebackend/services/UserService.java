package com.self.moodlebackend.services;

import com.self.moodlebackend.models.course.BasicStudentTotalGradeModel;
import com.self.moodlebackend.models.requests.user.UpdateUserDetailRequestModel;
import com.self.moodlebackend.models.responses.PagingResponse;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.user.FindTeacherByEmailResponseModel;
import com.self.moodlebackend.models.responses.user.GetUserDetailResponseModel;
import com.self.moodlebackend.models.responses.user.UpdateUserDetailResponseModel;
import java.util.UUID;

public interface UserService {
  Response<GetUserDetailResponseModel> getUserDetail(UUID userId);

  Response<UpdateUserDetailResponseModel> updateUserDetail(UpdateUserDetailRequestModel request);

  Response<FindTeacherByEmailResponseModel> findTeacherEmail(String teacherEmail);

  Response<PagingResponse<BasicStudentTotalGradeModel>> getStudentTotalGrade(
      UUID studentId, int page, int size);
}
