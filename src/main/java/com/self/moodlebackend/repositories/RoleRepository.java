package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.RoleEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RoleRepository extends JpaRepository<RoleEntity, UUID> {

  @Query("SELECT r.id FROM RoleEntity r WHERE CAST(r.role AS string) = :role")
  UUID findByRole(@Param(value = "role") String role);
}
