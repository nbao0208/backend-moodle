package com.self.moodlebackend.shared.enums;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

@RequiredArgsConstructor
public enum Role {
  USER(
      Set.of(
          Permission.USER_READ,
          Permission.USER_WRITE,
          Permission.USER_UPDATE,
          Permission.USER_DELETE)),
  TEACHER(
      Set.of(
          Permission.USER_READ,
          Permission.USER_WRITE,
          Permission.USER_UPDATE,
          Permission.USER_DELETE)),
  ADMIN(
      Set.of(
          Permission.USER_READ,
          Permission.USER_WRITE,
          Permission.USER_UPDATE,
          Permission.USER_DELETE));

  @Getter private final Set<Permission> permissions;

  public List<SimpleGrantedAuthority> getGrantedAuthorities() {
    List<SimpleGrantedAuthority> authorities =
        this.permissions.stream()
            .map(permission -> new SimpleGrantedAuthority(permission.name()))
            .collect(Collectors.toList());
    authorities.add(new SimpleGrantedAuthority("ROLE_" + this.name()));
    return authorities;
  }
}
