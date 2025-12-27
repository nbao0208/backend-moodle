package com.self.moodlebackend.models.responses.document;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateDocumentResponseModel {
  private UUID documentId;
}
