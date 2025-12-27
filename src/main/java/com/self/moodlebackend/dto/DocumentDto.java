package com.self.moodlebackend.dto;

import com.self.moodlebackend.models.requests.document.CreateDocumentRequestModel;
import com.self.moodlebackend.models.requests.document.UpdateDocumentRequestModel;
import com.self.moodlebackend.models.responses.document.CreateDocumentResponseModel;
import com.self.moodlebackend.models.responses.document.UpdateDocumentResponseModel;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.UUID;
import org.springframework.web.multipart.MultipartFile;

public interface DocumentDto {
  CreateDocumentResponseModel createDocument(
      MultipartFile uploadFile, CreateDocumentRequestModel request)
      throws GeneralSecurityException, IOException;

  UpdateDocumentResponseModel updateDocument(UpdateDocumentRequestModel request);

  String deleteDocument(UUID documentId, UUID teacherId)
      throws GeneralSecurityException, IOException;
}
