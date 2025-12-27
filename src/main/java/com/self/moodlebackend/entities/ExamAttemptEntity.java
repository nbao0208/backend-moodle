package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import com.self.moodlebackend.shared.enums.ExamStatus;
import jakarta.persistence.*;
import java.time.OffsetDateTime;
import lombok.*;
import org.hibernate.annotations.ColumnTransformer;

@Entity
@Table(name = "ms_exam_attempts")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ExamAttemptEntity extends BaseEntity {
  @ManyToOne
  @JoinColumn(
      name = "student_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_student_id_ms_exam_attempts"))
  private UserEntity student;

  @ManyToOne
  @JoinColumn(
      name = "exam_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_exam_id_ms_exam_attempts"))
  private ExamEntity exam;

  @Column(name = "final_score", nullable = false)
  private float finalScore;

  @Column(name = "start_at", nullable = false)
  private OffsetDateTime startAt;

  @Column(name = "submitted_at", nullable = false)
  private OffsetDateTime submittedAt;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, columnDefinition = "exam_status")
  @ColumnTransformer(write = "?::exam_status")
  private ExamStatus status;

  @Column(name = "teacher_comment")
  private String teacherComment;
}
