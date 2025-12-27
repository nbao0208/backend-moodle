package com.self.moodlebackend.models.exam;

import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BasicQuestionModel<TData> {
  private UUID questionId;
  private String title;
  private String description;
  private String questionType;
  private float score;
  private List<TData> choiceAnswers;
}
