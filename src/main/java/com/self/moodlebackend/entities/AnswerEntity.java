package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ms_answer")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AnswerEntity extends BaseEntity {
  @ManyToOne
  @JoinColumn(
      name = "question_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_question_id_ms_answer"))
  private QuestionEntity question;

  @Column(nullable = false)
  private String content;

  @Column(name = "is_correct", nullable = false)
  private Boolean isCorrect;
}
