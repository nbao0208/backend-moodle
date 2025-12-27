package com.self.moodlebackend.dao;

import com.self.moodlebackend.entities.DocumentEntity;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.UUID;
import org.springframework.web.multipart.MultipartFile;

public interface DocumentDao {
  DocumentEntity createDocument(
      MultipartFile uploadFile, UUID partId, UUID teacherId, String description)
      throws GeneralSecurityException, IOException;

  DocumentEntity updateDocument(UUID documentId, UUID teacherId, String description);

  boolean deleteDocument(UUID documentId, UUID teacherId)
      throws GeneralSecurityException, IOException;
}
