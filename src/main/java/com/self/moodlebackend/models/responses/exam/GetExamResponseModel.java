package com.self.moodlebackend.models.responses.exam;

import com.self.moodlebackend.models.exam.BasicQuestionModel;
import java.time.LocalDate;
import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetExamResponseModel<TData> {
  private String title;
  private String description;
  private LocalDate beginDate;
  private LocalDate endDate;
  private int timeLimit;
  private boolean isPublished;
  private float totalScore;
  private List<BasicQuestionModel<TData>> questions;
}
