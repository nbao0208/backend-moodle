package com.self.moodlebackend.services;

import com.self.moodlebackend.models.requests.part.CreatePartRequestModel;
import com.self.moodlebackend.models.requests.part.UpdatePartRequestModel;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.part.CreatePartResponseModel;
import com.self.moodlebackend.models.responses.part.GetPartDetailResponseModel;
import com.self.moodlebackend.models.responses.part.GetPartsInCourseResponseModel;
import com.self.moodlebackend.models.responses.part.UpdatePartResponseModel;
import java.util.UUID;

public interface PartService {
  Response<CreatePartResponseModel> creatPart(CreatePartRequestModel request);

  Response<GetPartsInCourseResponseModel> getPartsInCourse(UUID courseId);

  Response<UpdatePartResponseModel> updatePart(UpdatePartRequestModel request);

  Response<String> deletePart(UUID partId, UUID teacherId);

  Response<GetPartDetailResponseModel> getPartDetail(UUID partId);
}
