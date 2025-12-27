package com.self.moodlebackend.models.course;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BasicDocumentModel {
  private UUID documentId;
  private String name;
  private String description;
  private String url;
}
