package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.PartEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartRepository extends JpaRepository<PartEntity, UUID> {

  List<PartEntity> findAllByCourse_Id(UUID courseId);
}
