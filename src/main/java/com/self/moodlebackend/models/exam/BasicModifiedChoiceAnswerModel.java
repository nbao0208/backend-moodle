package com.self.moodlebackend.models.exam;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BasicModifiedChoiceAnswerModel {
  private UUID answerId;
  private String content;
  private boolean isCorrect;
}
