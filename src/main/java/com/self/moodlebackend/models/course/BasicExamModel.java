package com.self.moodlebackend.models.course;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BasicExamModel {
  private UUID examId;
  private boolean isHomework;
  private String title;
  private String description;
}
