package com.self.moodlebackend.services.impl;

import com.self.moodlebackend.dto.ExamDto;
import com.self.moodlebackend.models.exam.BasicChoiceAnswerModel;
import com.self.moodlebackend.models.requests.exam.*;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.exam.*;
import com.self.moodlebackend.services.ExamService;
import com.self.moodlebackend.shared.constants.MessageConstant;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class ExamServiceImpl implements ExamService {
  private final ExamDto examDto;

  @Value("${ocr.service_url}")
  private String OCR_SERVICE_URL;

  private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList("jpg", "jpeg", "png");

  @Override
  public Response<CreateExamResponseModel> createExam(CreateExamRequestModel request) {
    return Response.<CreateExamResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(examDto.createExam(request))
        .build();
  }

  @Override
  public Response<GetExamResponseModel<Map.Entry<UUID, BasicChoiceAnswerModel>>> viewExam(
      GetExamRequestModel request) {
    return Response.<GetExamResponseModel<Map.Entry<UUID, BasicChoiceAnswerModel>>>builder()
        .id(UUID.randomUUID().toString())
        .data(examDto.viewExam(request))
        .build();
  }

  @Override
  public Response<UpdateExamResponseModel> updateExam(UpdateExamRequestModel request) {
    return Response.<UpdateExamResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(examDto.updateExam(request))
        .build();
  }

  @Override
  public Response<GetExamResponseModel<Map.Entry<UUID, String>>> attemptExam(
      GetExamRequestModel request) {
    return Response.<GetExamResponseModel<Map.Entry<UUID, String>>>builder()
        .id(UUID.randomUUID().toString())
        .data(examDto.attemptExam(request))
        .build();
  }

  @Override
  public Response<SubmitExamResponseModel> submitExam(
      List<MultipartFile> submittedFiles, SubmitExamRequestModel request) {
    return Response.<SubmitExamResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(examDto.submitExam(submittedFiles, request))
        .build();
  }

  @Override
  public Response<MarkExamResponseModel> markExam(MarkExamRequestModel request) {
    return Response.<MarkExamResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(examDto.markExam(request))
        .build();
  }

  @Override
  public Response<GetAllExamAssignmentsResponseModel> getAllExamAssignments(
      GetAllExamAssignmentsRequestModel request) {
    return Response.<GetAllExamAssignmentsResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(examDto.getAllExamAssignments(request))
        .build();
  }

  @Override
  public Response<GetStudentDetailAssignmentResponseModel> getStudentDetailAssignment(
      UUID examAttemptId, UUID teacherId) {
    return Response.<GetStudentDetailAssignmentResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(examDto.getStudentDetailAssignment(examAttemptId, teacherId))
        .build();
  }

  @Override
  public Response<GetDetailResultResponseModel> getDetailResult(
      GetDetailResultRequestModel request) {
    return Response.<GetDetailResultResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(examDto.getDetailResult(request))
        .build();
  }

  @Override
  public Response<String> deleteExam(UUID examId, UUID teacherId) {
    return Response.<String>builder()
        .id(UUID.randomUUID().toString())
        .data(examDto.deleteExam(examId, teacherId))
        .build();
  }

  @Override
  public Response<Boolean> modifyAssignment(
      ModifyAssignmentRequestModel request, List<MultipartFile> updatedFiles) {
    return Response.<Boolean>builder()
        .id(UUID.randomUUID().toString())
        .data(examDto.modifyAssignment(request, updatedFiles))
        .build();
  }

  @Override
  public ByteArrayResource transformImage(MultipartFile file) {
    if (file == null || file.isEmpty()) {
      throw new IllegalArgumentException(MessageConstant.FILE_NOT_AVAILABLE);
    }

    String originalFilename = file.getOriginalFilename();
    if (originalFilename == null || !hasAllowedExtension(originalFilename)) {
      throw new IllegalArgumentException(MessageConstant.NOT_AN_IMAGE);
    }

    try {
      RestTemplate restTemplate = new RestTemplate();

      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.MULTIPART_FORM_DATA);

      MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
      body.add("image", new MultipartByteArrayResource(file.getBytes(), originalFilename));

      HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);
      ResponseEntity<String> response =
          restTemplate.postForEntity(OCR_SERVICE_URL, requestEntity, String.class);

      if (response.getStatusCode() != HttpStatus.OK) {
        throw new RuntimeException(MessageConstant.OCR_SERVICE_ISSUE + response.getStatusCode());
      }

      String ocrResult = response.getBody();
      if (ocrResult == null) {
        ocrResult = "";
      }

      return new ByteArrayResource(ocrResult.getBytes());
    } catch (IOException e) {
      throw new RuntimeException(MessageConstant.FAILED_TO_READ_FILE_CONTENT, e);
    }
  }

  private boolean hasAllowedExtension(String filename) {
    int lastDotIndex = filename.lastIndexOf(".");
    if (lastDotIndex == -1) {
      return false;
    }
    String ext = filename.substring(lastDotIndex + 1).toLowerCase();
    return ALLOWED_EXTENSIONS.contains(ext);
  }

  private static class MultipartByteArrayResource
      extends org.springframework.core.io.ByteArrayResource {
    private final String filename;

    public MultipartByteArrayResource(byte[] content, String filename) {
      super(content);
      this.filename = filename;
    }

    @Override
    public String getFilename() {
      return this.filename;
    }
  }
}
