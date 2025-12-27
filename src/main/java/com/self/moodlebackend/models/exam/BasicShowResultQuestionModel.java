package com.self.moodlebackend.models.exam;

import java.util.List;
import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BasicShowResultQuestionModel {
  private UUID questionId;
  private String title;
  private String description;
  private String questionType;
  private float score;
  private Float studentScore;
  private String content;
  private List<String> fileUrls;
  private String teacherFeedback;
  private List<BasicShowResultAnswerModel> answers;
}
