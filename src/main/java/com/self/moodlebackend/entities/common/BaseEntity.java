package com.self.moodlebackend.entities.common;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@MappedSuperclass
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public abstract class BaseEntity {
  @Id
  @GeneratedValue(generator = "uuid")
  private UUID id;

  @Column(name = "created_at", nullable = false)
  @CreationTimestamp
  private OffsetDateTime createdAt;

  @Column(name = "modified_at", nullable = false)
  @UpdateTimestamp
  private OffsetDateTime modifiedAt;

  @Column(name = "created_by", nullable = false)
  private UUID createdBy = UUID.fromString("00000000-0000-0000-0000-000000000000");

  @Column(name = "modified_by", nullable = false)
  private UUID modifiedBy = UUID.fromString("00000000-0000-0000-0000-000000000000");

  @Column(name = "is_deleted", nullable = false)
  private boolean isDeleted = false;
}
