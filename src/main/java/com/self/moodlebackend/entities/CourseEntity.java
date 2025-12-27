package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "ms_course")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CourseEntity extends BaseEntity {
  @Column(nullable = false)
  private String name;

  @Column(name = "max_students", nullable = false)
  private int maxStudents;

  @Column(name = "studying_students", nullable = false)
  private int studyingStudents;
}
