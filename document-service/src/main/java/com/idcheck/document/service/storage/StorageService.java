package com.idcheck.document.service.storage;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface StorageService {
    String storeFile(MultipartFile file, String documentId);
    Resource loadFileAsResource(String fileName);
    void deleteFile(String fileName);
}
