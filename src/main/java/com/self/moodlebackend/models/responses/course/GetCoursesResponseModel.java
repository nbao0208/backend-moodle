package com.self.moodlebackend.models.responses.course;

import com.self.moodlebackend.models.course.BasicCourseModel;
import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GetCoursesResponseModel {
  private List<BasicCourseModel> courses;
}
