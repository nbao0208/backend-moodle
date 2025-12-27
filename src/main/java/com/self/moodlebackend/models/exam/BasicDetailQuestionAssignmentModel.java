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
public class BasicDetailQuestionAssignmentModel {
  private UUID questionId;
  private String questionTitle;
  private String questionDescription;
  private String questionType;
  private float questionScore;
  private float userScore;
  private String questionAnswerContent;
  private List<String> answerFileUrls;
  private List<BasicChoiceAnswerModel> userChoicesAnswers;
  private List<BasicChoiceAnswerModel> choiceAnswers;
}
