package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "ms_part")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PartEntity extends BaseEntity {
  @ManyToOne
  @JoinColumn(
      name = "course_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_course_id_ms_part"))
  private CourseEntity course;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "description")
  private String description;
}
