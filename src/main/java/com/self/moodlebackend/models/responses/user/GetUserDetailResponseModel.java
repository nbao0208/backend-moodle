package com.self.moodlebackend.models.responses.user;

import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetUserDetailResponseModel {
  private String fullName;
  private String personalId;
  private String emailAddress;
  private String country;
  private String city;
  private List<String> roles;
  private List<String> attemptCourses;
}
