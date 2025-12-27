package com.self.moodlebackend.models.exam;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BasicShowResultAnswerModel {
  private UUID answerId;
  private String content;
  private boolean isCorrect;
  private boolean isSelected;
}
