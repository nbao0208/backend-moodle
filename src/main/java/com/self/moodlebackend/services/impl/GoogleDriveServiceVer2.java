package com.self.moodlebackend.services.impl;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.InputStreamContent;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.model.File;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.UserCredentials;
import com.self.moodlebackend.services.FileUploader;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GoogleDriveServiceVer2 implements FileUploader {
  @Value("${google.drive.upload-folder-id}")
  private String UPLOAD_FOLDER_ID;

  @Value("${google.drive.client_id}")
  private String CLIENT_ID;

  @Value("${google.drive.client_secret}")
  private String CLIENT_SECRET;

  @Value("${google.drive.drive_refresh_token}")
  private String REFRESH_TOKEN;

  @Value("${google.drive.application-name}")
  private String APPLICATION_NAME;

  private Drive getDriveService() throws GeneralSecurityException, IOException {
    UserCredentials userCredentials =
        UserCredentials.newBuilder()
            .setClientId(CLIENT_ID)
            .setClientSecret(CLIENT_SECRET)
            .setRefreshToken(REFRESH_TOKEN)
            .build();

    userCredentials.refreshIfExpired();

    HttpRequestInitializer requestInitializer = new HttpCredentialsAdapter(userCredentials);

    return new Drive.Builder(
            GoogleNetHttpTransport.newTrustedTransport(),
            GsonFactory.getDefaultInstance(),
            requestInitializer)
        .setApplicationName(APPLICATION_NAME)
        .build();
  }

  public String uploadFile(String fileName, InputStream content, String mimeType)
      throws GeneralSecurityException, IOException {
    File fileMetadata = new File();
    fileMetadata.setName(fileName);
    fileMetadata.setParents(Collections.singletonList(UPLOAD_FOLDER_ID));
    Drive driveService = this.getDriveService();

    File uploadedFile =
        driveService
            .files()
            .create(fileMetadata, new InputStreamContent(mimeType, content))
            .setFields("id, webViewLink, name")
            .execute();

    return uploadedFile.getId();
  }

  public String getFile(String getFileInfo) throws GeneralSecurityException, IOException {
    Drive driveService = this.getDriveService();
    File file = driveService.files().get(getFileInfo).setFields("id, webViewLink, name").execute();
    return file.getWebViewLink();
  }
}
