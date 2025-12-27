package com.self.moodlebackend.dao;

import com.self.moodlebackend.entities.UserAccountEntity;
import com.self.moodlebackend.entities.UserEntity;
import java.util.UUID;

public interface AuthenticationDao {
  UserAccountEntity registerUser(
      String username,
      String password,
      String personalId,
      String fullName,
      String emailAddress,
      String country,
      String city);

  UserAccountEntity loginUser(String username, String password);

  UserEntity forgotPasswordUser(String emailAddress);

  UserEntity resetPassword(UUID userId, String resetPassword);
}
