package com.self.moodlebackend.services.impl;

import com.self.moodlebackend.dto.PartDto;
import com.self.moodlebackend.models.requests.part.CreatePartRequestModel;
import com.self.moodlebackend.models.requests.part.UpdatePartRequestModel;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.part.CreatePartResponseModel;
import com.self.moodlebackend.models.responses.part.GetPartDetailResponseModel;
import com.self.moodlebackend.models.responses.part.GetPartsInCourseResponseModel;
import com.self.moodlebackend.models.responses.part.UpdatePartResponseModel;
import com.self.moodlebackend.services.PartService;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PartServiceImpl implements PartService {
  private final PartDto partDto;

  @Override
  public Response<CreatePartResponseModel> creatPart(CreatePartRequestModel request) {
    return Response.<CreatePartResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(partDto.createPart(request))
        .build();
  }

  @Override
  public Response<GetPartsInCourseResponseModel> getPartsInCourse(UUID courseId) {
    return Response.<GetPartsInCourseResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(partDto.getPartsInCourse(courseId))
        .build();
  }

  @Override
  public Response<UpdatePartResponseModel> updatePart(UpdatePartRequestModel request) {
    return Response.<UpdatePartResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(partDto.updatePart(request))
        .build();
  }

  @Override
  public Response<String> deletePart(UUID partId, UUID teacherId) {
    return Response.<String>builder()
        .id(UUID.randomUUID().toString())
        .data(partDto.deletePart(partId, teacherId))
        .build();
  }

  @Override
  public Response<GetPartDetailResponseModel> getPartDetail(UUID partId) {
    return Response.<GetPartDetailResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(partDto.getPartDetail(partId))
        .build();
  }
}
