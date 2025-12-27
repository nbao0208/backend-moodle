package com.self.moodlebackend.models.course;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BasicParticipantModel {
  private UUID userId;
  private String fullName;
  private String status;
  private Float finalScore;
}
