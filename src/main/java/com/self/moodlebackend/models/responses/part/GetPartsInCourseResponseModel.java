package com.self.moodlebackend.models.responses.part;

import com.self.moodlebackend.models.part.BasicPartModel;
import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetPartsInCourseResponseModel {
  private List<BasicPartModel> parts;
}
