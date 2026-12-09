package com.spring.SpringBootAI.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.spring.SpringBootAI.validation.UploadFileValidator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Service
public class DocumentStorageService {
    private final Path storageDirectory;
    private final UploadFileValidator fileValidator;

    @Autowired
    public DocumentStorageService(
            @Value("${app.file-storage.location:src/main/resources}") String storageLocation,
            UploadFileValidator fileValidator) {
        this(Path.of(storageLocation), fileValidator);
    }

    public DocumentStorageService(Path storageDirectory) {
        this(storageDirectory, new UploadFileValidator());
    }

    public DocumentStorageService(Path storageDirectory, UploadFileValidator fileValidator) {
        this.storageDirectory = storageDirectory;
        this.fileValidator = fileValidator;
    }

    public String store(MultipartFile file) {
        String extension = fileValidator.validate(file);
        String storedFilename = UUID.randomUUID() + extension;
        Path destination = storageDirectory.resolve(storedFilename);

        try {
            Files.createDirectories(storageDirectory);
            try (var inputStream = file.getInputStream()) {
                Files.copy(inputStream, destination);
            }
        } catch (IOException exception) {
            throw new DocumentStorageException("The uploaded file could not be stored.", exception);
        }

        return storedFilename;
    }
}
