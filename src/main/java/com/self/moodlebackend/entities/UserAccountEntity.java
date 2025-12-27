package com.self.moodlebackend.entities;

import com.self.moodlebackend.entities.common.BaseEntity;
import jakarta.persistence.*;
import java.util.Collection;
import java.util.List;
import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Entity
@Table(name = "ms_user_account")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Slf4j
public class UserAccountEntity extends BaseEntity implements UserDetails {
  @OneToOne
  @JoinColumn(
      name = "user_id",
      referencedColumnName = "id",
      nullable = false,
      unique = true,
      foreignKey = @ForeignKey(name = "FK_user_id_ms_user_account"))
  private UserEntity user;

  @Column(nullable = false)
  private String username;

  @Column(name = "hash_password", nullable = false)
  private String hashPassword;

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    //        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
    ////        user.getUserRoles().forEach(userRole ->
    // authorities.addAll(userRole.getRole().getRole().getGrantedAuthorities()));
    //        user.getCacheRoles().forEach(role ->
    // authorities.addAll(role.getRole().getGrantedAuthorities()));
    //        log.info("Authorities : {}", authorities);
    //        return authorities;
    return List.of();
  }

  @Override
  public String getUsername() {
    log.info("Username : {}", username);
    return this.username;
  }

  @Override
  public String getPassword() {
    return this.hashPassword;
  }

  @Override
  public boolean isAccountNonExpired() {
    return UserDetails.super.isAccountNonExpired();
  }

  @Override
  public boolean isAccountNonLocked() {
    return UserDetails.super.isAccountNonLocked();
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return UserDetails.super.isCredentialsNonExpired();
  }

  @Override
  public boolean isEnabled() {
    return UserDetails.super.isEnabled();
  }
}
