package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import com.self.moodlebackend.shared.enums.CourseStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnTransformer;

@Entity
@Table(name = "ms_user_course")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserCourseEntity extends BaseEntity {
  @ManyToOne
  @JoinColumn(
      name = "user_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_user_id_ms_user_course"))
  private UserEntity user;

  @ManyToOne
  @JoinColumn(
      name = "course_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_course_id_ms_user_course"))
  private CourseEntity course;

  @Column(name = "final_grade")
  private Float finalGrade;

  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false, columnDefinition = "course_status")
  @ColumnTransformer(write = "?::course_status")
  private CourseStatus status;
}
