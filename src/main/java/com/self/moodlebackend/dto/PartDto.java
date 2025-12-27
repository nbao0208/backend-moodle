package com.self.moodlebackend.dto;

import com.self.moodlebackend.models.requests.part.CreatePartRequestModel;
import com.self.moodlebackend.models.requests.part.UpdatePartRequestModel;
import com.self.moodlebackend.models.responses.part.CreatePartResponseModel;
import com.self.moodlebackend.models.responses.part.GetPartDetailResponseModel;
import com.self.moodlebackend.models.responses.part.GetPartsInCourseResponseModel;
import com.self.moodlebackend.models.responses.part.UpdatePartResponseModel;
import java.util.UUID;

public interface PartDto {
  CreatePartResponseModel createPart(CreatePartRequestModel request);

  GetPartsInCourseResponseModel getPartsInCourse(UUID courseId);

  UpdatePartResponseModel updatePart(UpdatePartRequestModel request);

  String deletePart(UUID partId, UUID teacherId);

  GetPartDetailResponseModel getPartDetail(UUID partId);
}
