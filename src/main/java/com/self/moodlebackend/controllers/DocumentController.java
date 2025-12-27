package com.self.moodlebackend.controllers;

import com.self.moodlebackend.models.requests.document.CreateDocumentRequestModel;
import com.self.moodlebackend.models.requests.document.UpdateDocumentRequestModel;
import com.self.moodlebackend.models.responses.Response;
import com.self.moodlebackend.models.responses.document.CreateDocumentResponseModel;
import com.self.moodlebackend.models.responses.document.UpdateDocumentResponseModel;
import com.self.moodlebackend.services.DocumentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/document")
@Tag(name = "Document Management", description = "Manage document")
@RequiredArgsConstructor
public class DocumentController {
  private final DocumentService documentService;

  @Operation(
      operationId = "createDocument",
      description = "Create document",
      summary = "Create a new document in part")
  @PostMapping(
      value = "/upload",
      consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
  public ResponseEntity<Response<CreateDocumentResponseModel>> createDocument(
      @RequestPart("file") MultipartFile file,
      @RequestPart("request") CreateDocumentRequestModel request)
      throws GeneralSecurityException, IOException {
    return ResponseEntity.ok(documentService.createDocument(file, request));
  }

  @Operation(
      operationId = "updateDocument",
      description = "Update document",
      summary = "Update a exist document in part")
  @PutMapping(
      value = "/update",
      produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<Response<UpdateDocumentResponseModel>> updateDocument(
      @RequestBody UpdateDocumentRequestModel request) {
    return ResponseEntity.ok(documentService.updateDocument(request));
  }

  @Operation(
      operationId = "deleteDocument",
      description = "Delete document",
      summary = "Delete a exist document in part")
  @DeleteMapping(value = "/{document_id}/{teacher_id}")
  public ResponseEntity<Response<String>> deleteDocument(
      @PathVariable(name = "document_id") UUID documentId,
      @PathVariable(name = "teacher_id") UUID teacherId)
      throws GeneralSecurityException, IOException {
    return ResponseEntity.ok(documentService.deleteDocument(documentId, teacherId));
  }
}
