package com.self.moodlebackend.models.requests.course;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterCourseRequestModel {
  private UUID userId;
  private UUID courseId;
}
