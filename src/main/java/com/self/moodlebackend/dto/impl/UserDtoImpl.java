package com.self.moodlebackend.dto.impl;

import com.self.moodlebackend.dao.UserDao;
import com.self.moodlebackend.dto.UserDto;
import com.self.moodlebackend.entities.UserCourseEntity;
import com.self.moodlebackend.entities.UserEntity;
import com.self.moodlebackend.models.course.BasicStudentTotalGradeModel;
import com.self.moodlebackend.models.requests.user.UpdateUserDetailRequestModel;
import com.self.moodlebackend.models.responses.PagingResponse;
import com.self.moodlebackend.models.responses.user.FindTeacherByEmailResponseModel;
import com.self.moodlebackend.models.responses.user.GetUserDetailResponseModel;
import com.self.moodlebackend.models.responses.user.UpdateUserDetailResponseModel;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserDtoImpl implements UserDto {
  private final UserDao userDao;

  @Override
  public GetUserDetailResponseModel getUserDetail(UUID userId) {
    List<UserCourseEntity> userCourseEntities = userDao.getUserDetail(userId);
    UserEntity user = userCourseEntities.get(0).getUser();
    List<String> roles =
        userDao.getUserRole(userId).stream()
            .map(userRole -> userRole.getRole().getRole().name())
            .toList();
    List<String> attemptCourses =
        userCourseEntities.get(0).getCourse() != null
            ? userCourseEntities.stream()
                .map(userCourseEntity -> userCourseEntity.getCourse().getName())
                .toList()
            : List.of();

    return GetUserDetailResponseModel.builder()
        .fullName(user.getFullName())
        .personalId(user.getPersonalId())
        .emailAddress(user.getEmailAddress())
        .country(user.getCountry())
        .city(user.getCity())
        .roles(roles)
        .attemptCourses(attemptCourses)
        .build();
  }

  @Override
  public UpdateUserDetailResponseModel updateUserDetail(UpdateUserDetailRequestModel request) {
    UserEntity userEntity =
        userDao.updateUserDetail(
            request.getUserId(),
            request.getFullName(),
            request.getPersonalId(),
            request.getEmailAddress(),
            request.getCountry(),
            request.getCity());

    return UpdateUserDetailResponseModel.builder().userId(userEntity.getId()).build();
  }

  @Override
  public FindTeacherByEmailResponseModel findTeacherByEmail(String teacherEmail) {
    UserEntity teacher = userDao.findTeacherByEmail(teacherEmail);
    return FindTeacherByEmailResponseModel.builder()
        .teacherId(teacher.getId())
        .teacherName(teacher.getFullName())
        .build();
  }

  @Override
  public PagingResponse<BasicStudentTotalGradeModel> getStudentTotalGrade(
      UUID studentId, int page, int size) {
    Page<UserCourseEntity> pageResult = userDao.getStudentTotalGrade(studentId, page, size);
    List<BasicStudentTotalGradeModel> studentTotalGrades =
        pageResult.stream()
            .map(
                result ->
                    BasicStudentTotalGradeModel.builder()
                        .courseId(result.getCourse().getId())
                        .courseName(result.getCourse().getName())
                        .finalScore(result.getFinalGrade() != null ? result.getFinalGrade() : 0)
                        .status(result.getStatus().name())
                        .build())
            .toList();

    return PagingResponse.<BasicStudentTotalGradeModel>builder()
        .page(pageResult.getNumber())
        .size(pageResult.getSize())
        .totalPages(pageResult.getTotalPages())
        .totalElements(pageResult.getTotalElements())
        .isEmpty(pageResult.isEmpty())
        .content(studentTotalGrades)
        .build();
  }
}
