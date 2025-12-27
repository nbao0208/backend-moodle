package com.self.moodlebackend.models.requests.exam;

import com.self.moodlebackend.models.exam.BasicQuestionAnsweredModel;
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
public class ModifyAssignmentRequestModel {
  private UUID studentId;
  private UUID examId;
  private List<UUID> updatedFileQuestions;
  private List<BasicQuestionAnsweredModel> updateQuestions;
}
