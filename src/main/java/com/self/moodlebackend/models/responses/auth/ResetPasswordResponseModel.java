package com.self.moodlebackend.models.responses.auth;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResetPasswordResponseModel {
  private UUID userId;
}
