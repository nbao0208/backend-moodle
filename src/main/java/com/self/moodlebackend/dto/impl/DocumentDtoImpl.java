package com.self.moodlebackend.dto.impl;

import com.self.moodlebackend.dao.DocumentDao;
import com.self.moodlebackend.dto.DocumentDto;
import com.self.moodlebackend.entities.DocumentEntity;
import com.self.moodlebackend.models.requests.document.CreateDocumentRequestModel;
import com.self.moodlebackend.models.requests.document.UpdateDocumentRequestModel;
import com.self.moodlebackend.models.responses.document.CreateDocumentResponseModel;
import com.self.moodlebackend.models.responses.document.UpdateDocumentResponseModel;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class DocumentDtoImpl implements DocumentDto {
  private final DocumentDao documentDao;

  @Override
  public CreateDocumentResponseModel createDocument(
      MultipartFile uploadFile, CreateDocumentRequestModel request)
      throws GeneralSecurityException, IOException {
    DocumentEntity documentEntity =
        documentDao.createDocument(
            uploadFile, request.getPartId(), request.getTeacherId(), request.getDescription());

    return CreateDocumentResponseModel.builder().documentId(documentEntity.getId()).build();
  }

  @Override
  public UpdateDocumentResponseModel updateDocument(UpdateDocumentRequestModel request) {
    DocumentEntity documentEntity =
        documentDao.updateDocument(
            request.getDocumentId(), request.getTeacherId(), request.getDescription());

    return UpdateDocumentResponseModel.builder().documentId(documentEntity.getId()).build();
  }

  @Override
  public String deleteDocument(UUID documentId, UUID teacherId)
      throws GeneralSecurityException, IOException {
    if (documentDao.deleteDocument(documentId, teacherId)) {
      return "Document deleted successfully";
    }
    return "Document unsuccessfully deleted";
  }
}
