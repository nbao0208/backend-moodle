package com.self.moodlebackend.models.requests.user;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateUserDetailRequestModel {
  private UUID userId;
  private String fullName;
  private String personalId;
  private String emailAddress;
  private String country;
  private String city;
}
