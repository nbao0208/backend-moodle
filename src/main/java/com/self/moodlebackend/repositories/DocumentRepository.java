package com.self.moodlebackend.repositories;

import com.self.moodlebackend.entities.DocumentEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository<DocumentEntity, UUID> {
  List<DocumentEntity> findAllByPart_Id(UUID partId);
}
