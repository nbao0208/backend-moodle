package com.self.moodlebackend.services.impl;

import com.self.moodlebackend.dto.UserDto;
import com.self.moodlebackend.models.course.BasicStudentTotalGradeModel;
import com.self.moodlebackend.models.requests.user.UpdateUserDetailRequestModel;
import com.self.moodlebackend.models.responses.PagingResponse;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.user.FindTeacherByEmailResponseModel;
import com.self.moodlebackend.models.responses.user.GetUserDetailResponseModel;
import com.self.moodlebackend.models.responses.user.UpdateUserDetailResponseModel;
import com.self.moodlebackend.services.UserService;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
  private final UserDto userDto;

  @Override
  public Response<GetUserDetailResponseModel> getUserDetail(UUID userId) {
    return Response.<GetUserDetailResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(userDto.getUserDetail(userId))
        .build();
  }

  @Override
  public Response<UpdateUserDetailResponseModel> updateUserDetail(
      UpdateUserDetailRequestModel request) {
    return Response.<UpdateUserDetailResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(userDto.updateUserDetail(request))
        .build();
  }

  @Override
  public Response<FindTeacherByEmailResponseModel> findTeacherEmail(String teacherEmail) {
    return Response.<FindTeacherByEmailResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(userDto.findTeacherByEmail(teacherEmail))
        .build();
  }

  @Override
  public Response<PagingResponse<BasicStudentTotalGradeModel>> getStudentTotalGrade(
      UUID studentId, int page, int size) {
    return Response.<PagingResponse<BasicStudentTotalGradeModel>>builder()
        .id(UUID.randomUUID().toString())
        .data(userDto.getStudentTotalGrade(studentId, page, size))
        .build();
  }
}
