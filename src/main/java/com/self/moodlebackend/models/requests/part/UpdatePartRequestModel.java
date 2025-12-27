package com.self.moodlebackend.models.requests.part;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdatePartRequestModel {
  private UUID partId;
  private UUID teacherId;
  private String name;
  private String description;
}
