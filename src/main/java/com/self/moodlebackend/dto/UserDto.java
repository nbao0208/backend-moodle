package com.self.moodlebackend.dto;

import com.self.moodlebackend.models.course.BasicStudentTotalGradeModel;
import com.self.moodlebackend.models.requests.user.UpdateUserDetailRequestModel;
import com.self.moodlebackend.models.responses.PagingResponse;
import com.self.moodlebackend.models.responses.user.FindTeacherByEmailResponseModel;
import com.self.moodlebackend.models.responses.user.GetUserDetailResponseModel;
import com.self.moodlebackend.models.responses.user.UpdateUserDetailResponseModel;
import java.util.UUID;

public interface UserDto {
  GetUserDetailResponseModel getUserDetail(UUID userId);

  UpdateUserDetailResponseModel updateUserDetail(UpdateUserDetailRequestModel request);

  FindTeacherByEmailResponseModel findTeacherByEmail(String teacherEmail);

  PagingResponse<BasicStudentTotalGradeModel> getStudentTotalGrade(
      UUID studentId, int page, int size);
}
