package com.self.moodlebackend.models.part;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BasicPartModel {
  private UUID partId;
  private String name;
  private String description;
}
