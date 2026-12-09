package com.spring.SpringBootAI.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.mock.web.MockMultipartFile;
import com.spring.SpringBootAI.validation.UploadValidationException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DocumentStorageServiceTests {
    @TempDir
    Path temporaryDirectory;

    @Test
    void storesNonEmptyPdfAndDocWithUniqueSafeNames() throws IOException {
        Path storageDirectory = temporaryDirectory.resolve("src").resolve("main").resolve("resources");
        DocumentStorageService service = new DocumentStorageService(storageDirectory);
        byte[] content = {1, 2, 3};

        String pdfName = service.store(new MockMultipartFile("file", "resume.pdf", "application/pdf", content));
        String docName = service.store(new MockMultipartFile("file", "resume.DOC", "application/msword", content));
        String pathLikeName = service.store(
                new MockMultipartFile("file", "..\\outside\\resume.pdf", "application/pdf", content));

        assertEquals(".pdf", extensionOf(pdfName));
        assertEquals(".doc", extensionOf(docName));
        assertEquals(".pdf", extensionOf(pathLikeName));
        org.junit.jupiter.api.Assertions.assertNotEquals(pdfName, docName);
        org.junit.jupiter.api.Assertions.assertNotEquals(pdfName, pathLikeName);
        assertArrayEquals(content, Files.readAllBytes(storageDirectory.resolve(pdfName)));
        try (var storedFiles = Files.list(storageDirectory)) {
            assertEquals(3, storedFiles.count());
        }
    }

    @Test
    void rejectsUnsupportedExtensionBeforeWriting() throws IOException {
        Path storageDirectory = temporaryDirectory.resolve("src").resolve("main").resolve("resources");
        DocumentStorageService service = new DocumentStorageService(storageDirectory);
        MockMultipartFile file = new MockMultipartFile("file", "resume.docx", "application/octet-stream", new byte[]{1});

        assertThrows(UploadValidationException.class, () -> service.store(file));
        assertDirectoryDoesNotExist(storageDirectory);
    }

    @Test
    void rejectsEmptyFileBeforeWriting() throws IOException {
        Path storageDirectory = temporaryDirectory.resolve("src").resolve("main").resolve("resources");
        DocumentStorageService service = new DocumentStorageService(storageDirectory);
        MockMultipartFile file = new MockMultipartFile("file", "empty.pdf", "application/pdf", new byte[0]);

        assertThrows(UploadValidationException.class, () -> service.store(file));
        assertDirectoryDoesNotExist(storageDirectory);
    }

    @Test
    void rejectsMissingFileBeforeWriting() throws IOException {
        Path storageDirectory = temporaryDirectory.resolve("src").resolve("main").resolve("resources");
        DocumentStorageService service = new DocumentStorageService(storageDirectory);

        assertThrows(UploadValidationException.class, () -> service.store(null));
        assertDirectoryDoesNotExist(storageDirectory);
    }

    private static String extensionOf(String filename) {
        return filename.substring(filename.lastIndexOf('.'));
    }

    private static void assertDirectoryDoesNotExist(Path path) throws IOException {
        assertFalse(Files.exists(path));
    }
}
