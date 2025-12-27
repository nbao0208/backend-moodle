package com.self.moodlebackend.models.course;

import java.util.List;
import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BasicCourseModel {
  private UUID id;
  private String name;
  private int maxStudents;
  private int studyingStudents;
  private List<String> assignedTeachers;
  private List<String> assignedTeacherIds;
}
