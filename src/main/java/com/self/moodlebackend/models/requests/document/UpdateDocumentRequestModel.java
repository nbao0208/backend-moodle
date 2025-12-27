package com.self.moodlebackend.models.requests.document;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateDocumentRequestModel {
  private UUID documentId;
  private UUID teacherId;
  private String description;
}
