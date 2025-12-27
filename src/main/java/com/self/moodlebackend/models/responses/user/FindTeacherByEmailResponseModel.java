package com.self.moodlebackend.models.responses.user;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FindTeacherByEmailResponseModel {
  private UUID teacherId;
  private String teacherName;
}
