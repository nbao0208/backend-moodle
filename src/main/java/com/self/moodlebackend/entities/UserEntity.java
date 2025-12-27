package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ms_user")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserEntity extends BaseEntity {
  @Column(name = "personal_id", nullable = false)
  private String personalId;

  @Column(name = "full_name", nullable = false)
  private String fullName;

  @Column(name = "email_address", nullable = false)
  private String emailAddress;

  @Column(name = "country", nullable = false, length = 50)
  private String country;

  @Column(name = "city", nullable = false, length = 100)
  private String city;

  //    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch =
  // FetchType.EAGER)
  //    private List<UserRoleEntity> userRoles;
  //
  //    @Transient
  //    private transient List<RoleEntity> cacheRoles;
  //
  //    public List<RoleEntity> getCacheRoles() {
  //        if (cacheRoles == null) {
  //            this.cacheRoles =
  // userRoles.stream().map(UserRoleEntity::getRole).collect(Collectors.toList());
  //        }
  //        return cacheRoles;
  //    }
}
