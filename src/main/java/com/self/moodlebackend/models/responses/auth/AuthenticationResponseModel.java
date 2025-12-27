package com.self.moodlebackend.models.responses.auth;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationResponseModel {
  private String accessToken;
  private String refreshToken;
  private UUID userId;
}
