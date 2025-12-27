package com.self.moodlebackend.services;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.InputStreamContent;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.DriveScopes;
import com.google.api.services.drive.model.File;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class GoogleDriveService {
  private static final JsonFactory JSON_FACTORY = GsonFactory.getDefaultInstance();
  private static final List<String> SCOPES = Collections.singletonList(DriveScopes.DRIVE);

  @Value("${google.drive.key-file-resource}")
  private Resource keyFileResource;

  @Value("${google.drive.application-name}")
  private String applicationName;

  @Value("${google.drive.upload-folder-id}")
  private String UPLOAD_FOLDER_ID;

  public Drive getDriveService() throws GeneralSecurityException, IOException {
    final NetHttpTransport HTTP_TRANSPORT = GoogleNetHttpTransport.newTrustedTransport();

    GoogleCredentials credentials =
        GoogleCredentials.fromStream(keyFileResource.getInputStream()).createScoped(SCOPES);

    HttpRequestInitializer requestInitializer = new HttpCredentialsAdapter(credentials);
    return new Drive.Builder(HTTP_TRANSPORT, JSON_FACTORY, requestInitializer)
        .setApplicationName(applicationName)
        .build();
  }

  public File uploadFile(String fileName, InputStream content, String mimeType)
      throws GeneralSecurityException, IOException {
    File fileMetadata = new File();
    fileMetadata.setName(fileName);
    fileMetadata.setParents(Collections.singletonList(UPLOAD_FOLDER_ID));
    Drive driveService = this.getDriveService();

    return driveService
        .files()
        .create(fileMetadata, new InputStreamContent(mimeType, content))
        .setFields("id, webViewLink, name")
        .execute();
  }

  public File getFile(String fileId) throws GeneralSecurityException, IOException {
    Drive driveService = this.getDriveService();

    return driveService.files().get(fileId).setFields("id, webViewLink, name").execute();
  }
}
