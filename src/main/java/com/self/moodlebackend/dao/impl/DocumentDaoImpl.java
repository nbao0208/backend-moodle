package com.self.moodlebackend.dao.impl;

import com.self.moodlebackend.dao.DocumentDao;
import com.self.moodlebackend.entities.DocumentEntity;
import com.self.moodlebackend.entities.PartEntity;
import com.self.moodlebackend.exceptions.drives.GoogleDriveException;
import com.self.moodlebackend.repositories.DocumentRepository;
import com.self.moodlebackend.repositories.PartRepository;
import com.self.moodlebackend.services.FileUploader;
import com.self.moodlebackend.shared.constants.MessageConstant;
import com.self.moodlebackend.shared.enums.FileStatus;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

@Repository
@RequiredArgsConstructor
public class DocumentDaoImpl implements DocumentDao {
  private final DocumentRepository documentRepository;
  private final PartRepository partRepository;
  private final FileUploader googleDriveServiceVer2;
  private final FileUploader gcsService;

  @Override
  public DocumentEntity createDocument(
      MultipartFile uploadFile, UUID partId, UUID teacherId, String description) {
    PartEntity partEntity =
        partRepository
            .findById(partId)
            .orElseThrow(() -> new IllegalArgumentException(MessageConstant.INVALID_PART_ID));
    DocumentEntity documentEntity =
        documentRepository.save(
            DocumentEntity.builder()
                .part(partEntity)
                .description(description)
                .name(uploadFile.getOriginalFilename())
                .status(FileStatus.IN_PROGRESS)
                .createdBy(teacherId)
                .modifiedBy(teacherId)
                .build());
    try {
      String uploadedFileGetInfo = this.uploadFileToGoogleDrive(uploadFile, documentEntity);
      documentEntity.setStatus(FileStatus.SUCCESS);
      documentEntity.setGetFileInfo(uploadedFileGetInfo);
      return documentRepository.save(documentEntity);
    } catch (Exception e) {
      documentEntity.setStatus(FileStatus.ERROR);
      documentRepository.save(documentEntity);
      throw new GoogleDriveException(e.getMessage());
    }
  }

  @Override
  public DocumentEntity updateDocument(UUID documentId, UUID teacherId, String description) {
    DocumentEntity documentEntity =
        documentRepository
            .findById(documentId)
            .orElseThrow(() -> new IllegalArgumentException(MessageConstant.INVALID_DOCUMENT_ID));
    documentEntity.setDescription(description);
    documentEntity.setModifiedBy(teacherId);
    return documentRepository.save(documentEntity);
  }

  @Override
  public boolean deleteDocument(UUID documentId, UUID teacherId)
      throws GeneralSecurityException, IOException {
    DocumentEntity documentEntity =
        documentRepository
            .findById(documentId)
            .orElseThrow(() -> new IllegalArgumentException(MessageConstant.INVALID_DOCUMENT_ID));
    documentEntity.setModifiedBy(teacherId);
    documentEntity.setDeleted(true);
    documentRepository.save(documentEntity);
    return true;
  }

  private String uploadFileToGoogleDrive(MultipartFile uploadFile, DocumentEntity document)
      throws Exception {
    String fileName = document.getId().toString();
    String mimeType = uploadFile.getContentType();
    InputStream content = uploadFile.getInputStream();

    return gcsService.uploadFile(fileName, content, mimeType);
  }
}
