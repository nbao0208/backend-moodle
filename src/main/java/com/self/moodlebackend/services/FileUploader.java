package com.self.moodlebackend.services;

import java.io.InputStream;

public interface FileUploader {
  String uploadFile(String fileName, InputStream content, String mimeType) throws Exception;

  String getFile(String getFileInfo) throws Exception;
}
