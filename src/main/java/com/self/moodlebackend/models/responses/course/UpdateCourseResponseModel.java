package com.self.moodlebackend.models.responses.course;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateCourseResponseModel {
  private UUID courseId;
}
