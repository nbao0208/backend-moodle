package com.self.moodlebackend.models.responses.course;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DisenrollCourseResponseModel {
  private boolean success;
}
