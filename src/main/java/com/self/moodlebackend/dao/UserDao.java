package com.self.moodlebackend.dao;

import com.self.moodlebackend.entities.UserCourseEntity;
import com.self.moodlebackend.entities.UserEntity;
import com.self.moodlebackend.entities.UserRoleEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;

public interface UserDao {
  List<UserCourseEntity> getUserDetail(UUID userId);

  List<UserRoleEntity> getUserRole(UUID userId);

  UserEntity updateUserDetail(
      UUID userId,
      String fullName,
      String personalId,
      String emailAddress,
      String country,
      String city);

  UserEntity findTeacherByEmail(String teacherEmail);

  Page<UserCourseEntity> getStudentTotalGrade(UUID studentId, int page, int size);
}
