package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "ms_user_question_answer")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserQuestionAnswerEntity extends BaseEntity {
  @ManyToOne
  @JoinColumn(
      name = "question_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_question_id_ms_user_question_answer"))
  private QuestionEntity question;

  @ManyToOne
  @JoinColumn(
      name = "attempt_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_attempt_id_ms_user_question_answer"))
  private ExamAttemptEntity attempt;

  @Column(name = "answer_content")
  private String answerContent;

  @Column(name = "score")
  private Float score;

  @Column(name = "teacher_feedback")
  private String teacherFeedback;
}
