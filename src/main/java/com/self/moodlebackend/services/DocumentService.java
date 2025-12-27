package com.self.moodlebackend.services;

import com.self.moodlebackend.models.requests.document.CreateDocumentRequestModel;
import com.self.moodlebackend.models.requests.document.UpdateDocumentRequestModel;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.document.CreateDocumentResponseModel;
import com.self.moodlebackend.models.responses.document.UpdateDocumentResponseModel;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.UUID;
import org.springframework.web.multipart.MultipartFile;

public interface DocumentService {
  Response<CreateDocumentResponseModel> createDocument(
      MultipartFile uploadFile, CreateDocumentRequestModel request)
      throws GeneralSecurityException, IOException;

  Response<UpdateDocumentResponseModel> updateDocument(UpdateDocumentRequestModel request);

  Response<String> deleteDocument(UUID documentId, UUID teacherId)
      throws GeneralSecurityException, IOException;
}
