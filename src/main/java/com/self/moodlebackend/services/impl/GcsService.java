package com.self.moodlebackend.services.impl;

import com.google.cloud.storage.Blob;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import com.self.moodlebackend.services.FileUploader;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class GcsService implements FileUploader {
  @Value("${gcs.bucket-name}")
  private String bucketName;

  @Value("${gcs.subdirectory}")
  private String bucketSubdirectory;

  private final Storage storage;

  public String uploadFile(String fileName, InputStream content, String mimeType)
      throws IOException {
    String filePath = bucketSubdirectory + "/" + fileName;
    BlobId blobId = BlobId.of(bucketName, filePath);
    Blob uploadedFile =
        storage.create(
            BlobInfo.newBuilder(blobId).setContentType(mimeType).build(), content.readAllBytes());

    log.info("Uploaded file name:{}", uploadedFile.getName());
    return uploadedFile.getName();
  }

  public String getFile(String fileName) {
    BlobInfo blobInfo = BlobInfo.newBuilder(bucketName, fileName).build();
    URL signed_url =
        storage.signUrl(blobInfo, 15, TimeUnit.MINUTES, Storage.SignUrlOption.withV4Signature());
    return signed_url.toString();
  }
}
