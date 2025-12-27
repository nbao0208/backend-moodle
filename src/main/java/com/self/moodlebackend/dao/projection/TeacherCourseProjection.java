package com.self.moodlebackend.dao.projection;

import java.util.UUID;

public interface TeacherCourseProjection {
  UUID getCourseId();

  String getCourseName();

  int getMaxStudents();

  int getStudyingStudents();

  String[] getAssignedTeachers();

  String[] getAssignedTeacherIds();
}
