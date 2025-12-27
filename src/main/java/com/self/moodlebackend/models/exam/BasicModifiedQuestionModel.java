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
public class BasicModifiedQuestionModel {
  private UUID questionId;
  private String title;
  private String description;
  private String questionType;
  private float score;
  private List<UUID> deletedAnswerIds;
  private List<BasicChoiceAnswerModel> addAnswers;
  private List<BasicModifiedChoiceAnswerModel> modifiedAnswers;
}
