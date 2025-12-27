package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import com.self.moodlebackend.shared.enums.QuestionType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.ColumnTransformer;

@Entity
@Table(name = "ms_question")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class QuestionEntity extends BaseEntity {
  @ManyToOne
  @JoinColumn(
      name = "exam_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_exam_id_ms_question"))
  private ExamEntity exam;

  @Column(nullable = false)
  private String title;

  @Column(nullable = false)
  private String description;

  @Column(name = "question_type", nullable = false, columnDefinition = "question_type")
  @Enumerated(EnumType.STRING)
  @ColumnTransformer(write = "?::question_type")
  private QuestionType questionType;

  @Column(nullable = false)
  private float score;
}
