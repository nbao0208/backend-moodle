package com.self.moodlebackend.dto;

import com.self.moodlebackend.models.exam.BasicChoiceAnswerModel;
import com.self.moodlebackend.models.requests.exam.*;
import com.self.moodlebackend.models.responses.exam.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.web.multipart.MultipartFile;

public interface ExamDto {
  CreateExamResponseModel createExam(CreateExamRequestModel request);

  GetExamResponseModel<Map.Entry<UUID, BasicChoiceAnswerModel>> viewExam(
      GetExamRequestModel request);

  UpdateExamResponseModel updateExam(UpdateExamRequestModel request);

  GetExamResponseModel<Map.Entry<UUID, String>> attemptExam(GetExamRequestModel request);

  SubmitExamResponseModel submitExam(
      List<MultipartFile> submittedFiles, SubmitExamRequestModel request);

  MarkExamResponseModel markExam(MarkExamRequestModel request);

  GetAllExamAssignmentsResponseModel getAllExamAssignments(
      GetAllExamAssignmentsRequestModel request);

  GetStudentDetailAssignmentResponseModel getStudentDetailAssignment(
      UUID examAttemptId, UUID teacherId);

  GetDetailResultResponseModel getDetailResult(GetDetailResultRequestModel request);

  String deleteExam(UUID examId, UUID teacherId);

  Boolean modifyAssignment(ModifyAssignmentRequestModel request, List<MultipartFile> updatedFiles);
}
