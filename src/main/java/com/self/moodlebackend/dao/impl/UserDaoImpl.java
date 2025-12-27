package com.self.moodlebackend.dao.impl;

import com.self.moodlebackend.dao.UserDao;
import com.self.moodlebackend.entities.UserCourseEntity;
import com.self.moodlebackend.entities.UserEntity;
import com.self.moodlebackend.entities.UserRoleEntity;
import com.self.moodlebackend.exceptions.user.UserNotFoundException;
import com.self.moodlebackend.repositories.UserCourseRepository;
import com.self.moodlebackend.repositories.UserRepository;
import com.self.moodlebackend.repositories.UserRoleRepository;
import com.self.moodlebackend.shared.constants.MessageConstant;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class UserDaoImpl implements UserDao {
  private final UserCourseRepository userCourseRepository;
  private final UserRepository userRepository;
  private final UserRoleRepository userRoleRepository;

  @Override
  public List<UserCourseEntity> getUserDetail(UUID userId) {
    UserEntity userEntity =
        userRepository
            .findById(userId)
            .orElseThrow(
                () ->
                    new UserNotFoundException(
                        String.format(MessageConstant.USER_NOT_FOUND, userId)));
    List<UserCourseEntity> userCourseEntities = userCourseRepository.findAllByUser_Id(userId);
    if (userCourseEntities.isEmpty()) {
      return List.of(UserCourseEntity.builder().user(userEntity).build());
    }
    return userCourseEntities;
  }

  @Override
  public List<UserRoleEntity> getUserRole(UUID userId) {
    return userRoleRepository.findAllByUser_Id(userId);
  }

  @Override
  public UserEntity updateUserDetail(
      UUID userId,
      String fullName,
      String personalId,
      String emailAddress,
      String country,
      String city) {
    UserEntity userEntity =
        userRepository
            .findById(userId)
            .orElseThrow(
                () ->
                    new UserNotFoundException(
                        String.format(MessageConstant.USER_NOT_FOUND, userId)));
    userEntity.setFullName(fullName);
    userEntity.setPersonalId(personalId);
    userEntity.setEmailAddress(emailAddress);
    userEntity.setCountry(country);
    userEntity.setCity(city);
    userEntity.setModifiedBy(userId);
    return userRepository.save(userEntity);
  }

  @Override
  public UserEntity findTeacherByEmail(String teacherEmail) {
    UserRoleEntity teacher =
        userRoleRepository
            .findTeacherByEmail(teacherEmail)
            .orElseThrow(() -> new UserNotFoundException(MessageConstant.USER_NOT_FOUND));
    return teacher.getUser();
  }

  @Override
  public Page<UserCourseEntity> getStudentTotalGrade(UUID studentId, int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return userCourseRepository.findByUserId(studentId, pageable);
  }
}
