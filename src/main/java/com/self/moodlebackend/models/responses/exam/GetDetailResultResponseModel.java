package com.self.moodlebackend.models.responses.exam;

import com.self.moodlebackend.models.exam.BasicShowResultQuestionModel;
import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetDetailResultResponseModel {
  private String title;
  private String description;
  private float finalScore;
  private String teacherComment;
  private List<BasicShowResultQuestionModel> questions;
}
