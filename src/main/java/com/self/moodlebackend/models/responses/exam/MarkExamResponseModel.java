package com.self.moodlebackend.models.responses.exam;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MarkExamResponseModel {
  private boolean isMarked;
  private String studentName;
  private float studentFinalResult;
}
