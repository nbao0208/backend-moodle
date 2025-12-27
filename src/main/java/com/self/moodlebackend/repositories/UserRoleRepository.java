package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.UserRoleEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRoleRepository extends JpaRepository<UserRoleEntity, UUID> {
  @Query(
      value =
          "select ur from UserRoleEntity ur where ur.user.id = :id and ur.role.role = 'TEACHER'")
  Optional<UserRoleEntity> findTeacherById(@Param(value = "id") UUID id);

  List<UserRoleEntity> findAllByUser_Id(UUID id);

  @Query(
      value =
          "select ur from UserRoleEntity ur where ur.user.emailAddress = :email and ur.role.role = 'TEACHER' and ur.isDeleted != true")
  Optional<UserRoleEntity> findTeacherByEmail(@Param(value = "email") String email);
}
