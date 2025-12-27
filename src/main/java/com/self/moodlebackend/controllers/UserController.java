package com.self.moodlebackend.controllers;

import com.self.moodlebackend.models.course.BasicStudentTotalGradeModel;
import com.self.moodlebackend.models.requests.user.UpdateUserDetailRequestModel;
import com.self.moodlebackend.models.responses.PagingResponse;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.user.FindTeacherByEmailResponseModel;
import com.self.moodlebackend.models.responses.user.GetUserDetailResponseModel;
import com.self.moodlebackend.models.responses.user.UpdateUserDetailResponseModel;
import com.self.moodlebackend.services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@Tag(name = "User Management", description = "Manage user")
@RequiredArgsConstructor
public class UserController {
  private final UserService userService;

  @Operation(
      operationId = "getUserDetail",
      description = "Get user detail",
      summary = "Get user detail information by user id")
  @GetMapping(
      value = "/{user_id}",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<GetUserDetailResponseModel>> getUserDetail(
      @PathVariable(name = "user_id") UUID userId) {
    return ResponseEntity.ok(userService.getUserDetail(userId));
  }

  @Operation(
      operationId = "updateUserDetail",
      description = "Update user detail",
      summary = "Update user detail information by user id")
  @PutMapping(
      value = "/update",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<UpdateUserDetailResponseModel>> updateUserDetail(
      @RequestBody UpdateUserDetailRequestModel request) {
    return ResponseEntity.ok(userService.updateUserDetail(request));
  }

  @Operation(
      operationId = "findTeacherByEmail",
      description = "Find teacher by email",
      summary = "Find teacher by email")
  @GetMapping(
      value = "/teacher/{teacher_email}",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<FindTeacherByEmailResponseModel>> findTeacherByEmail(
      @PathVariable(name = "teacher_email") String teacherEmail) {
    return ResponseEntity.ok(userService.findTeacherEmail(teacherEmail));
  }

  @Operation(
      operationId = "getStudentGrade",
      description = "Get student grade in system",
      summary = "Get student grade in system")
  @GetMapping(
      value = "grade/{student_id}/{page}/{size}",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<PagingResponse<BasicStudentTotalGradeModel>>> getStudentTotalGrade(
      @PathVariable(name = "student_id") UUID studentId,
      @PathVariable(name = "page") int page,
      @PathVariable(name = "size") int size) {
    return ResponseEntity.ok(userService.getStudentTotalGrade(studentId, page, size));
  }
}
