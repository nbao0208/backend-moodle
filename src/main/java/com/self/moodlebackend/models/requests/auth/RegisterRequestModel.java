package com.self.moodlebackend.models.requests.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequestModel {
  private String username;
  private String password;
  private String personalId;
  private String fullName;
  private String emailAddress;
  private String country;
  private String city;
}
