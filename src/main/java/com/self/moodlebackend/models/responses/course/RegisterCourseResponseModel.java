package com.self.moodlebackend.models.responses.course;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterCourseResponseModel {
  private Boolean isRegistered;
  private UUID courseId;
}
