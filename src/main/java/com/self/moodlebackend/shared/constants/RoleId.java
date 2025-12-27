package com.self.moodlebackend.shared.constants;

import com.self.moodlebackend.repositories.RoleRepository;
import com.self.moodlebackend.shared.enums.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleId {
  private final RoleRepository roleRepository;

  public String getRoleUserId() {
    return roleRepository.findByRole(Role.USER.name()).toString();
  }

  public String getRoleTeacherId() {
    return roleRepository.findByRole(Role.TEACHER.name()).toString();
  }

  public String getRoleAdminId() {
    return roleRepository.findByRole(Role.ADMIN.name()).toString();
  }
}
