package com.self.moodlebackend.models.responses.exam;

import com.self.moodlebackend.models.exam.BasicExamAssignmentModel;
import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetAllExamAssignmentsResponseModel {
  private List<BasicExamAssignmentModel> studentAssignments;
}
