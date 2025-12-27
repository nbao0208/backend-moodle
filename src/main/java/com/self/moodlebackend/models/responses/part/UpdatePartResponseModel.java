package com.self.moodlebackend.models.responses.part;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdatePartResponseModel {
  private UUID partId;
}
