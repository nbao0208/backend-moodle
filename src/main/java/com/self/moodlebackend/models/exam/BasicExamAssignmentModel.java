package com.self.moodlebackend.models.exam;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BasicExamAssignmentModel {
  private UUID examAttemptId;
  private String studentName;
  private String status;
  private float score;
}
