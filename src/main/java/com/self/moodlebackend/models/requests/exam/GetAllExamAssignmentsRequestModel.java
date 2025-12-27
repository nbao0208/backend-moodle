package com.self.moodlebackend.models.requests.exam;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetAllExamAssignmentsRequestModel {
  private UUID teacherId;
  private UUID examId;
}
