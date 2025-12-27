package com.self.moodlebackend.dao.impl;

import com.self.moodlebackend.dao.AuthenticationDao;
import com.self.moodlebackend.entities.UserAccountEntity;
import com.self.moodlebackend.entities.UserEntity;
import com.self.moodlebackend.entities.UserRoleEntity;
import com.self.moodlebackend.exceptions.user.EmailNotFoundException;
import com.self.moodlebackend.exceptions.user.RoleNotFoundException;
import com.self.moodlebackend.exceptions.user.UserNotFoundException;
import com.self.moodlebackend.repositories.RoleRepository;
import com.self.moodlebackend.repositories.UserAccountRepository;
import com.self.moodlebackend.repositories.UserRepository;
import com.self.moodlebackend.repositories.UserRoleRepository;
import com.self.moodlebackend.shared.constants.MessageConstant;
import com.self.moodlebackend.shared.constants.RoleId;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class AuthenticationDaoImpl implements AuthenticationDao {
  private final UserRepository userRepository;
  private final UserAccountRepository userAccountRepository;
  private final UserRoleRepository userRoleRepository;
  private final RoleRepository roleRepository;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationManager authenticationManager;
  private final RoleId roleId;

  @Override
  public UserAccountEntity registerUser(
      String username,
      String password,
      String personalId,
      String fullName,
      String emailAddress,
      String country,
      String city) {
    UserEntity userEntity =
        this.createUserByCommonInfo(personalId, fullName, emailAddress, country, city);
    userRepository.save(userEntity);
    UserAccountEntity userAccountEntity =
        this.createUserAccountByCommonInfo(userEntity, username, password);
    userAccountRepository.save(userAccountEntity);
    userRoleRepository.save(this.createUserRoleByCommonInfo(userEntity));
    return userAccountEntity;
  }

  @Override
  public UserAccountEntity loginUser(String username, String password) {
    authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
    return userAccountRepository
        .findByUsername(username)
        .orElseThrow(
            () ->
                new UserNotFoundException(String.format(MessageConstant.USER_NOT_FOUND, username)));
  }

  @Override
  public UserEntity forgotPasswordUser(String emailAddress) {
    return userRepository
        .findByEmailAddress(emailAddress)
        .orElseThrow(
            () ->
                new EmailNotFoundException(
                    String.format(MessageConstant.EMAIL_UNEXIST, emailAddress)));
  }

  @Override
  public UserEntity resetPassword(UUID userId, String resetPassword) {
    UserAccountEntity userAccountEntity =
        userAccountRepository
            .findByUserId(userId)
            .orElseThrow(
                () ->
                    new UserNotFoundException(
                        String.format(MessageConstant.USER_NOT_FOUND, userId)));
    userAccountEntity.setHashPassword(passwordEncoder.encode(resetPassword));
    userAccountRepository.save(userAccountEntity);
    return userRepository
        .findById(userId)
        .orElseThrow(
            () -> new UserNotFoundException(String.format(MessageConstant.USER_NOT_FOUND, userId)));
  }

  private UserEntity createUserByCommonInfo(
      String personalId, String fullName, String emailAddress, String country, String city) {
    return UserEntity.builder()
        .personalId(personalId)
        .fullName(fullName)
        .emailAddress(emailAddress)
        .country(country)
        .city(city)
        .build();
  }

  private UserRoleEntity createUserRoleByCommonInfo(UserEntity userEntity) {
    return UserRoleEntity.builder()
        .user(userEntity)
        .role(
            roleRepository
                .findById(UUID.fromString(roleId.getRoleUserId()))
                .orElseThrow(
                    () ->
                        new RoleNotFoundException(
                            String.format(MessageConstant.ROLE_NOT_FOUND, roleId.getRoleUserId()))))
        .build();
  }

  private UserAccountEntity createUserAccountByCommonInfo(
      UserEntity userEntity, String username, String password) {
    return UserAccountEntity.builder()
        .user(userEntity)
        .username(username)
        .hashPassword(passwordEncoder.encode(password))
        .build();
  }
}
