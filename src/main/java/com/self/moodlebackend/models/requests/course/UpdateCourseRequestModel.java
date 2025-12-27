package com.self.moodlebackend.models.requests.course;

import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateCourseRequestModel {
  private UUID courseId;
  private UUID teacherUpdateId;
  private List<UUID> extraTeacherIds;
  private List<UUID> deletedTeacherIds;
  private String name;
  private int maxStudents;
}
