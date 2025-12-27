package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import jakarta.persistence.*;
import java.time.OffsetDateTime;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "ms_exam")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ExamEntity extends BaseEntity {
  @ManyToOne
  @JoinColumn(
      name = "part_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_part_id_ms_exam"))
  private PartEntity part;

  @ManyToOne
  @JoinColumn(
      name = "teacher_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_teacher_id_ms_exam"))
  private UserEntity teacher;

  @Column(nullable = false)
  private String title;

  private String description;

  @Column(name = "begin_date")
  private OffsetDateTime beginDate;

  @Column(name = "end_date")
  private OffsetDateTime endDate;

  @Column(name = "time_limit", nullable = false)
  private int timeLimit;

  @Column(name = "is_published", nullable = false)
  private boolean isPublished;

  @Column(name = "is_homework", nullable = false)
  private boolean isHomework;

  @Column(name = "total_score", nullable = false)
  private float totalScore;
}
