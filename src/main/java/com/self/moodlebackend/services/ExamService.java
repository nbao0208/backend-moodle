package com.self.moodlebackend.services;

import com.self.moodlebackend.models.exam.BasicChoiceAnswerModel;
import com.self.moodlebackend.models.requests.exam.*;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.exam.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.web.multipart.MultipartFile;

public interface ExamService {
  Response<CreateExamResponseModel> createExam(CreateExamRequestModel request);

  Response<GetExamResponseModel<Map.Entry<UUID, BasicChoiceAnswerModel>>> viewExam(
      GetExamRequestModel request);

  Response<UpdateExamResponseModel> updateExam(UpdateExamRequestModel request);

  Response<GetExamResponseModel<Map.Entry<UUID, String>>> attemptExam(GetExamRequestModel request);

  Response<SubmitExamResponseModel> submitExam(
      List<MultipartFile> submittedFiles, SubmitExamRequestModel request);

  Response<MarkExamResponseModel> markExam(MarkExamRequestModel request);

  Response<GetAllExamAssignmentsResponseModel> getAllExamAssignments(
      GetAllExamAssignmentsRequestModel request);

  Response<GetStudentDetailAssignmentResponseModel> getStudentDetailAssignment(
      UUID examAttemptId, UUID teacherId);

  Response<GetDetailResultResponseModel> getDetailResult(GetDetailResultRequestModel request);

  Response<String> deleteExam(UUID examId, UUID teacherId);

  Response<Boolean> modifyAssignment(
      ModifyAssignmentRequestModel request, List<MultipartFile> updatedFiles);

  ByteArrayResource transformImage(MultipartFile file);
}
