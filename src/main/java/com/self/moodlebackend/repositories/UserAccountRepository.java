package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.UserAccountEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserAccountRepository extends JpaRepository<UserAccountEntity, UUID> {
  Optional<UserAccountEntity> findByUsername(String username);

  @Query(value = "select ua from UserAccountEntity ua where ua.user.id = :user_id")
  Optional<UserAccountEntity> findByUserId(@Param(value = "user_id") UUID userId);
}
