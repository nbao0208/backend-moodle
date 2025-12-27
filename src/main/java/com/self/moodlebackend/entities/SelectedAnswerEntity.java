package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ms_selected_answer")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SelectedAnswerEntity extends BaseEntity {
  @ManyToOne
  @JoinColumn(
      name = "user_question_answer_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_user_question_answer_id_ms_selected_answer"))
  private UserQuestionAnswerEntity userQuestionAnswer;

  @ManyToOne
  @JoinColumn(
      name = "answer_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_answer_id_ms_selected_answer"))
  private AnswerEntity answer;
}
