package com.self.moodlebackend.models.responses.exam;

import com.self.moodlebackend.models.exam.BasicDetailQuestionAssignmentModel;
import java.util.List;
import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetStudentDetailAssignmentResponseModel {
  private UUID studentId;
  private UUID examId;
  private String examTitle;
  private String examDescription;
  private List<BasicDetailQuestionAssignmentModel> detailQuestionAssignments;
}
