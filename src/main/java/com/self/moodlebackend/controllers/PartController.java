package com.self.moodlebackend.controllers;

import com.self.moodlebackend.models.requests.part.CreatePartRequestModel;
import com.self.moodlebackend.models.requests.part.UpdatePartRequestModel;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.part.CreatePartResponseModel;
import com.self.moodlebackend.models.responses.part.GetPartDetailResponseModel;
import com.self.moodlebackend.models.responses.part.GetPartsInCourseResponseModel;
import com.self.moodlebackend.models.responses.part.UpdatePartResponseModel;
import com.self.moodlebackend.services.PartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/part")
@Tag(name = "Part Management", description = "Manage part")
@RequiredArgsConstructor
public class PartController {
  private final PartService partService;

  @Operation(
      operationId = "getPartsInCourse",
      description = "Get parts in course",
      summary = "Get all parts in course")
  @GetMapping(
      value = "/all-parts/course/{course_id}",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<GetPartsInCourseResponseModel>> getPartsInCourse(
      @PathVariable(name = "course_id") UUID courseId) {
    return ResponseEntity.ok(partService.getPartsInCourse(courseId));
  }

  @Operation(
      operationId = "getPartDetail",
      description = "Get part detail",
      summary = "Get part detail information by part id")
  @GetMapping(
      value = "/{part_id}",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<GetPartDetailResponseModel>> getPartDetail(
      @PathVariable(name = "part_id") UUID partId) {
    return ResponseEntity.ok(partService.getPartDetail(partId));
  }

  @Operation(
      operationId = "createPart",
      description = "Create part",
      summary = "Create a new part in course")
  @PostMapping(
      value = "/create",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<CreatePartResponseModel>> createPart(
      @RequestBody CreatePartRequestModel request) {
    return ResponseEntity.ok(partService.creatPart(request));
  }

  @Operation(
      operationId = "updatePart",
      description = "Update part",
      summary = "Update a part in course")
  @PutMapping(
      value = "/update",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<UpdatePartResponseModel>> updatePart(
      @RequestBody UpdatePartRequestModel request) {
    return ResponseEntity.ok(partService.updatePart(request));
  }

  @Operation(
      operationId = "deletePart",
      description = "Delete part",
      summary = "Delete a part in course")
  @DeleteMapping(value = "delete/{part_id}/{teacher_id}")
  public ResponseEntity<Response<String>> deletePart(
      @PathVariable(name = "part_id") UUID partId,
      @PathVariable(name = "teacher_id") UUID courseId) {
    return ResponseEntity.ok(partService.deletePart(partId, courseId));
  }
}
