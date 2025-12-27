package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "ms_teacher_course")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class TeacherCourseEntity extends BaseEntity {
  @ManyToOne
  @JoinColumn(
      name = "teacher_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_teacher_id_ms_teacher_course"))
  private UserEntity teacher;

  @ManyToOne
  @JoinColumn(
      name = "course_id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_course_id_ms_teacher_course"))
  private CourseEntity course;
}
