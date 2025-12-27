package com.self.moodlebackend.controllers;

import com.self.moodlebackend.models.exam.BasicChoiceAnswerModel;
import com.self.moodlebackend.models.requests.exam.*;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.exam.*;
import com.self.moodlebackend.services.ExamService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
@RequestMapping("/api/v1/exam")
@Tag(name = "Exam Management", description = "Manage exam")
@RequiredArgsConstructor
public class ExamController {
  private final ExamService examService;

  @Operation(
      operationId = "createExam",
      description = "Create an exam",
      summary = "Create an exam from a part")
  @PostMapping(
      value = "",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<CreateExamResponseModel>> createExam(
      @RequestBody CreateExamRequestModel request) {
    return ResponseEntity.ok(examService.createExam(request));
  }

  @Operation(
      operationId = "attemptExam",
      description = "Attempt an exam",
      summary = "User attempt an exam")
  @PostMapping(
      value = "/attempt",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<GetExamResponseModel<Map.Entry<UUID, String>>>> attemptExam(
      @RequestBody GetExamRequestModel request) {
    return ResponseEntity.ok(examService.attemptExam(request));
  }

  @Operation(
      operationId = "viewExam",
      description = "View an exam",
      summary = "Teacher view an exam")
  @PostMapping(
      value = "/view",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<GetExamResponseModel<Map.Entry<UUID, BasicChoiceAnswerModel>>>>
      viewExam(@RequestBody GetExamRequestModel request) {
    return ResponseEntity.ok(examService.viewExam(request));
  }

  @Operation(
      operationId = "updateExam",
      description = "Update exam",
      summary = "Update an exam from a part")
  @PutMapping(
      value = "/update",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<UpdateExamResponseModel>> updateExam(
      @RequestBody UpdateExamRequestModel request) {
    return ResponseEntity.ok(examService.updateExam(request));
  }

  @Operation(
      operationId = "deleteExam",
      description = "Delete exam",
      summary = "Delete an exam from a part")
  @DeleteMapping(value = "/{exam_id}/{teacher_id}")
  public ResponseEntity<Response<String>> deleteExam(
      @PathVariable(name = "exam_id") UUID examId,
      @PathVariable(name = "teacher_id") UUID teacherId) {
    return ResponseEntity.ok(examService.deleteExam(examId, teacherId));
  }

  @Operation(
      operationId = "submitExam",
      description = "Submit exam",
      summary = "User submit an exam, each submitted file should be fileName_questionId.ext")
  @PostMapping(
      value = "/submit",
      consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
  public ResponseEntity<Response<SubmitExamResponseModel>> submitExam(
      @RequestPart(value = "files", required = false) List<MultipartFile> submittedFiles,
      @RequestPart("request") SubmitExamRequestModel request) {
    return ResponseEntity.ok(examService.submitExam(submittedFiles, request));
  }

  @Operation(
      operationId = "getExamResult",
      description = "Get exam result",
      summary = "Get exam result done by a student")
  @PostMapping(
      value = "/detail-result",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<GetDetailResultResponseModel>> getDetailResult(
      @RequestBody GetDetailResultRequestModel request) {
    return ResponseEntity.ok(examService.getDetailResult(request));
  }

  @Operation(
      operationId = "markExam",
      description = "Mark exam",
      summary = "Teacher mark an exam done by a student")
  @PutMapping(
      value = "/mark",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<MarkExamResponseModel>> markExam(
      @RequestBody MarkExamRequestModel request) {
    return ResponseEntity.ok(examService.markExam(request));
  }

  @Operation(
      operationId = "getAllExamAssignments",
      description = "Get all exam assignments",
      summary = "Teacher get all student's assignment in an exam")
  @PostMapping(
      value = "/exam-assignments",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<GetAllExamAssignmentsResponseModel>> getAllExamAssignments(
      @RequestBody GetAllExamAssignmentsRequestModel request) {
    return ResponseEntity.ok(examService.getAllExamAssignments(request));
  }

  @Operation(
      operationId = "getDetailAssignment",
      description = "Get detail assignment",
      summary = "Get detail assignment of student in an exam")
  @GetMapping(value = "/detail-assignment/{exam_attempt_id}/{teacher_id}")
  public ResponseEntity<Response<GetStudentDetailAssignmentResponseModel>>
      getStudentDetailAssignment(
          @PathVariable(value = "exam_attempt_id") UUID examAttemptId,
          @PathVariable(value = "teacher_id") UUID teacherId) {
    return ResponseEntity.ok(examService.getStudentDetailAssignment(examAttemptId, teacherId));
  }

  @Operation(
      operationId = "transformImageToFile",
      description = "Transform the image content to docx/pdf",
      summary = "Transform the image content to docx/pdf")
  @PostMapping(
      value = "/transform",
      consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
  public ResponseEntity<ByteArrayResource> transformImageToFile(
      @RequestPart(value = "file") MultipartFile file) {
    return ResponseEntity.ok()
        .contentType(MediaType.APPLICATION_JSON)
        .body(examService.transformImage(file));
  }

  @Operation(
      operationId = "modifyAssignment",
      description = "Modify student assignment",
      summary = "Student modify their assignments")
  @PutMapping(
      value = "/modify/student/assignment",
      consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
  public ResponseEntity<Response<Boolean>> modifyAssignment(
      @RequestPart(value = "files") List<MultipartFile> updatedFiles,
      @RequestPart(value = "request") ModifyAssignmentRequestModel request) {
    log.info("Modify assigment API");
    return ResponseEntity.ok(examService.modifyAssignment(request, updatedFiles));
  }
}
