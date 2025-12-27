package com.self.moodlebackend.services.impl;

import com.self.moodlebackend.dto.DocumentDto;
import com.self.moodlebackend.models.requests.document.CreateDocumentRequestModel;
import com.self.moodlebackend.models.requests.document.UpdateDocumentRequestModel;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.document.CreateDocumentResponseModel;
import com.self.moodlebackend.models.responses.document.UpdateDocumentResponseModel;
import com.self.moodlebackend.services.DocumentService;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {
  private final DocumentDto documentDto;

  @Override
  public Response<CreateDocumentResponseModel> createDocument(
      MultipartFile uploadFile, CreateDocumentRequestModel request)
      throws GeneralSecurityException, IOException {
    return Response.<CreateDocumentResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(documentDto.createDocument(uploadFile, request))
        .build();
  }

  @Override
  public Response<UpdateDocumentResponseModel> updateDocument(UpdateDocumentRequestModel request) {
    return Response.<UpdateDocumentResponseModel>builder()
        .id(UUID.randomUUID().toString())
        .data(documentDto.updateDocument(request))
        .build();
  }

  @Override
  public Response<String> deleteDocument(UUID documentId, UUID teacherId)
      throws GeneralSecurityException, IOException {
    return Response.<String>builder()
        .id(UUID.randomUUID().toString())
        .data(documentDto.deleteDocument(documentId, teacherId))
        .build();
  }
}
