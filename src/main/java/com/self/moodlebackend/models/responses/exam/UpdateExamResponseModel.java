package com.self.moodlebackend.models.responses.exam;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateExamResponseModel {
  private UUID examId;
  private Map<UUID, List<UUID>> addedQuestionAndAnswerIds;
}
