package com.self.moodlebackend.models.course;

import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BasicStudentCourseGradeModel {
  private UUID examId;
  private String examTitle;
  private Float finalScore;
  private String teacherFeedback;
}
