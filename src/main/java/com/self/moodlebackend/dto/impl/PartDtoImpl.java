package com.self.moodlebackend.dto.impl;

import com.self.moodlebackend.dao.PartDao;
import com.self.moodlebackend.dto.PartDto;
import com.self.moodlebackend.entities.DocumentEntity;
import com.self.moodlebackend.entities.ExamEntity;
import com.self.moodlebackend.entities.PartEntity;
import com.self.moodlebackend.exceptions.drives.GoogleDriveException;
import com.self.moodlebackend.models.course.BasicDocumentModel;
import com.self.moodlebackend.models.course.BasicExamModel;
import com.self.moodlebackend.models.part.BasicPartModel;
import com.self.moodlebackend.models.requests.part.CreatePartRequestModel;
import com.self.moodlebackend.models.requests.part.UpdatePartRequestModel;
import com.self.moodlebackend.models.responses.part.CreatePartResponseModel;
import com.self.moodlebackend.models.responses.part.GetPartDetailResponseModel;
import com.self.moodlebackend.models.responses.part.GetPartsInCourseResponseModel;
import com.self.moodlebackend.models.responses.part.UpdatePartResponseModel;
import com.self.moodlebackend.services.FileUploader;
import com.self.moodlebackend.shared.enums.FileStatus;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PartDtoImpl implements PartDto {
  private final PartDao partDao;
  private final FileUploader googleDriveServiceVer2;
  private final FileUploader gcsService;

  @Override
  public CreatePartResponseModel createPart(CreatePartRequestModel request) {
    PartEntity partEntity =
        partDao.createPart(
            request.getCourseId(),
            request.getTeacherId(),
            request.getName(),
            request.getDescription());

    return CreatePartResponseModel.builder().partId(partEntity.getId()).build();
  }

  @Override
  public GetPartsInCourseResponseModel getPartsInCourse(UUID courseId) {
    List<BasicPartModel> responseParts =
        partDao.getPartsInCourse(courseId).stream()
            .filter(partEntity -> !partEntity.isDeleted())
            .map(
                partEntity ->
                    BasicPartModel.builder()
                        .partId(partEntity.getId())
                        .name(partEntity.getName())
                        .description(partEntity.getDescription())
                        .build())
            .toList();

    return GetPartsInCourseResponseModel.builder().parts(responseParts).build();
  }

  @Override
  public UpdatePartResponseModel updatePart(UpdatePartRequestModel request) {
    PartEntity partEntity =
        partDao.updatePart(
            request.getPartId(),
            request.getTeacherId(),
            request.getName(),
            request.getDescription());

    return UpdatePartResponseModel.builder().partId(partEntity.getId()).build();
  }

  @Override
  public String deletePart(UUID partId, UUID teacherId) {
    partDao.deletePart(partId, teacherId);
    return "Successfully deleted";
  }

  @Override
  public GetPartDetailResponseModel getPartDetail(UUID partId) {
    Map.Entry<PartEntity, Map.Entry<List<DocumentEntity>, List<ExamEntity>>> partDetail =
        partDao.getPartDetail(partId);
    return GetPartDetailResponseModel.builder()
        .name(partDetail.getKey().getName())
        .description(partDetail.getKey().getDescription())
        .documents(this.parseDocumentEntities(partDetail.getValue().getKey()))
        .exams(this.parseExamEntities(partDetail.getValue().getValue()))
        .build();
  }

  private List<BasicDocumentModel> parseDocumentEntities(List<DocumentEntity> documentEntities) {
    return documentEntities.stream()
        .filter(
            documentEntity ->
                !documentEntity.isDeleted() && !documentEntity.getStatus().equals(FileStatus.ERROR))
        .map(
            documentEntity -> {
              try {
                String uploadedFileWebViewLink =
                    gcsService.getFile(documentEntity.getGetFileInfo());
                return BasicDocumentModel.builder()
                    .documentId(documentEntity.getId())
                    .name(documentEntity.getName())
                    .description(documentEntity.getDescription())
                    .url(uploadedFileWebViewLink)
                    .build();
              } catch (Exception e) {
                throw new GoogleDriveException(e.getMessage());
              }
            })
        .toList();
  }

  private List<BasicExamModel> parseExamEntities(List<ExamEntity> examEntities) {
    return examEntities.stream()
        .filter(examEntity -> !examEntity.isDeleted())
        .map(
            examEntity ->
                BasicExamModel.builder()
                    .examId(examEntity.getId())
                    .isHomework(examEntity.isHomework())
                    .title(examEntity.getTitle())
                    .description(examEntity.getDescription())
                    .build())
        .toList();
  }
}
