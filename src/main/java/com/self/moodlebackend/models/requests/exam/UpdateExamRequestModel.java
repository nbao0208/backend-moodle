package com.self.moodlebackend.models.requests.exam;

import com.self.moodlebackend.models.exam.BasicChoiceAnswerModel;
import com.self.moodlebackend.models.exam.BasicModifiedQuestionModel;
import com.self.moodlebackend.models.exam.BasicQuestionModel;
import java.time.LocalDate;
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
public class UpdateExamRequestModel {
  private UUID examId;
  private UUID teacherId;
  private String title;
  private String description;
  private LocalDate beginDate;
  private LocalDate endDate;
  private int timeLimit;
  private boolean isPublished;
  private float totalScore;
  private List<UUID> deletedQuestionIds;
  private List<BasicQuestionModel<BasicChoiceAnswerModel>> addQuestions;
  private List<BasicModifiedQuestionModel> modifiedQuestions;
}
