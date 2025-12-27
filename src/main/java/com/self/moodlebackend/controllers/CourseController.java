package com.self.moodlebackend.controllers;

import com.self.moodlebackend.models.course.BasicCourseModel;
import com.self.moodlebackend.models.course.BasicParticipantModel;
import com.self.moodlebackend.models.course.BasicStudentCourseGradeModel;
import com.self.moodlebackend.models.requests.course.CreateCourseRequestModel;
import com.self.moodlebackend.models.requests.course.DisenrollCourseRequestModel;
import com.self.moodlebackend.models.requests.course.RegisterCourseRequestModel;
import com.self.moodlebackend.models.requests.course.UpdateCourseRequestModel;
import com.self.moodlebackend.models.responses.PagingResponse;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.course.*;
import com.self.moodlebackend.services.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/course")
@Tag(name = "Course Management", description = "Manage course")
@RequiredArgsConstructor
public class CourseController {
  private final CourseService courseService;

  @Operation(
      operationId = "getAllCourses",
      description = "Get all courses",
      summary = "Get all courses in moodle")
  @GetMapping(
      value = "/get/{page}/{size}",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<PagingResponse<BasicCourseModel>>> getAllCourses(
      @PathVariable(value = "page") int page, @PathVariable(value = "size") int size) {
    return ResponseEntity.ok(courseService.getAllCourses(page, size));
  }

  @Operation(
      operationId = "getCoursesUserAttempt",
      description = "Get courses user attempt",
      summary = "Get courses user attempt in moodle")
  @GetMapping(
      value = "/user/{user_id}/{page}/{size}",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<PagingResponse<BasicCourseModel>>> getCoursesUserAttempt(
      @PathVariable(name = "user_id") UUID userId,
      @PathVariable(name = "page") int page,
      @PathVariable(name = "size") int size) {
    return ResponseEntity.ok(courseService.getCoursesUserAttempt(userId, page, size));
  }

  @Operation(
      operationId = "createCourse",
      description = "Create course",
      summary = "Create a new course in moodle")
  @PostMapping(
      value = "",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<CreateCourseResponseModel>> createCourse(
      @RequestBody CreateCourseRequestModel request) {
    return ResponseEntity.ok(courseService.createCourse(request));
  }

  @Operation(
      operationId = "updateCourse",
      description = "Update course",
      summary = "Update a course in moodle")
  @PutMapping(
      value = "/update",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<UpdateCourseResponseModel>> updateCourse(
      @RequestBody UpdateCourseRequestModel request) {
    log.info(request.toString());
    return ResponseEntity.ok(courseService.updateCourse(request));
  }

  @Operation(
      operationId = "registerCourse",
      description = "Register course",
      summary = "Register a course in moodle by a student")
  @PostMapping(
      value = "/register",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<RegisterCourseResponseModel>> registerCourse(
      @RequestBody RegisterCourseRequestModel request) {
    return ResponseEntity.ok(courseService.registerCourse(request));
  }

  @Operation(
      operationId = "deleteCourse",
      description = "Delete course",
      summary = "Delete a course in moodle by a teacher")
  @DeleteMapping(value = "/{course_id}/{teacher_id}")
  public ResponseEntity<Response<String>> deleteCourse(
      @PathVariable(name = "course_id") UUID courseId,
      @PathVariable(name = "teacher_id") UUID teacherId) {
    return ResponseEntity.ok(courseService.deleteCourse(courseId, teacherId));
  }

  @Operation(
      operationId = "disenrollCourse",
      description = "Disenroll course",
      summary = "Student disenroll the course that they registered")
  @PutMapping(
      value = "/disenroll",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<DisenrollCourseResponseModel>> disenrollCourse(
      @RequestBody DisenrollCourseRequestModel request) {
    return ResponseEntity.ok(courseService.disenrollCourse(request));
  }

  @Operation(
      operationId = "getCourseParticipants",
      description = "Get course participants",
      summary = "Get all participants of specific course")
  @GetMapping(
      value = "/participants/{course_id}/{page}/{size}",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<PagingResponse<BasicParticipantModel>>> getCourseParticipants(
      @PathVariable(name = "course_id") UUID courseId,
      @PathVariable(name = "page") int page,
      @PathVariable(name = "size") int size) {
    return ResponseEntity.ok(courseService.getCourseParticipants(courseId, page, size));
  }

  @Operation(
      operationId = "getStudentGradeInCourse",
      description = "Get student's grade in course",
      summary = "Get all student result in specific course")
  @GetMapping(
      value = "grade/{student_id}/{course_id}/{page}/{size}",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<PagingResponse<BasicStudentCourseGradeModel>>>
      getStudentGradeInCourse(
          @PathVariable(name = "student_id") UUID studentId,
          @PathVariable(name = "course_id") UUID courseId,
          @PathVariable(name = "page") int page,
          @PathVariable(name = "size") int size) {
    return ResponseEntity.ok(
        courseService.getStudentGradeInCourse(studentId, courseId, page, size));
  }
}
