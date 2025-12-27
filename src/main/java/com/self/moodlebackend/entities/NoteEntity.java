package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ms_note")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class NoteEntity extends BaseEntity {
  @ManyToOne
  @JoinColumn(
      name = "user_course_id",
      referencedColumnName = "id",
      foreignKey = @ForeignKey(name = "FK_user_course_id_ms_note"),
      nullable = false)
  private UserCourseEntity userCourse;

  @ManyToOne
  @JoinColumn(
      name = "part_id",
      referencedColumnName = "id",
      foreignKey = @ForeignKey(name = "FK_part_id_ms_note"),
      nullable = false)
  private PartEntity part;

  @Column(name = "content", nullable = false)
  private String content;
}
