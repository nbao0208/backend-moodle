package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import com.self.moodlebackend.shared.enums.FileStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "ms_document")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class DocumentEntity extends BaseEntity {
  @ManyToOne
  @JoinColumn(
      name = "part_id",
      referencedColumnName = "id",
      nullable = false,
      foreignKey = @ForeignKey(name = "FK_part_id_ms_document"))
  private PartEntity part;

  private String description;

  @Column(nullable = false)
  private String name;

  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false)
  private FileStatus status;

  @Column(name = "get_file_info", nullable = false)
  private String getFileInfo;
}
