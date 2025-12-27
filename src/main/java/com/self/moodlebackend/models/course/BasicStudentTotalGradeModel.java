package com.self.moodlebackend.models.course;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BasicStudentTotalGradeModel {
  private UUID courseId;
  private String courseName;
  private Float finalScore;
  private String status;
}
