package com.self.moodlebackend.models.requests.exam;

import com.self.moodlebackend.models.exam.BasicMarkedQuestionModel;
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
public class MarkExamRequestModel {
  private UUID teacherId;
  private UUID studentId;
  private UUID examId;
  private List<BasicMarkedQuestionModel> markedQuestions;
  private String teacherComment;
}
