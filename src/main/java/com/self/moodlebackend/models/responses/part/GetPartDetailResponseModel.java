package com.self.moodlebackend.models.responses.part;

import com.self.moodlebackend.models.course.BasicDocumentModel;
import com.self.moodlebackend.models.course.BasicExamModel;
import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetPartDetailResponseModel {
  private String name;
  private String description;
  private List<BasicDocumentModel> documents;
  private List<BasicExamModel> exams;
}
