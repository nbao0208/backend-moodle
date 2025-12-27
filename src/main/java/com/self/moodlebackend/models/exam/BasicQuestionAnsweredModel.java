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
public class BasicQuestionAnsweredModel {
  private UUID questionId;
  private String answerContent;
  private List<UUID> choiceAnswerIds;
}
