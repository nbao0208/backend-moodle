package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import com.self.moodlebackend.shared.enums.FileStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "ms_answer_files")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AnswerFileEntity extends BaseEntity {
  @ManyToOne
  @JoinColumn(
      name = "user_question_answer_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_user_question_answer_id_ms_answer_files"))
  private UserQuestionAnswerEntity userQuestionAnswer;

  @Column(name = "file_name", nullable = false)
  private String fileName;

  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false)
  private FileStatus status;

  @Column(name = "get_file_info", nullable = false)
  private String getFileInfo;
}
