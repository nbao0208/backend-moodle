package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import com.self.moodlebackend.shared.enums.Role;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnTransformer;

@Entity
@Table(name = "ms_role")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class RoleEntity extends BaseEntity {
  @Enumerated(EnumType.STRING)
  @Column(name = "role", nullable = false, columnDefinition = "role")
  @ColumnTransformer(write = "?::role")
  private Role role;
}
