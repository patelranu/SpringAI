package com.spring.SpringBootAI.controller;

import com.spring.SpringBootAI.service.DocumentStorageService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class DocumentUploadControllerTests {
    @TempDir
    Path temporaryDirectory;

    private Path storageDirectory;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        storageDirectory = temporaryDirectory.resolve("src").resolve("main").resolve("resources");
        DocumentStorageService storageService = new DocumentStorageService(storageDirectory);
        mockMvc = MockMvcBuilders.standaloneSetup(new DocumentUploadController(storageService))
                .setControllerAdvice(new ApiExceptionHandler())
                .build();
    }

    @Test
    void uploadsPdfAndDoc() throws Exception {
        mockMvc.perform(multipart("/api/files")
                        .file(new MockMultipartFile("file", "resume.pdf", "application/pdf", new byte[]{1, 2})))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("File uploaded successfully."))
                .andExpect(jsonPath("$.filename").value(org.hamcrest.Matchers.endsWith(".pdf")));

        mockMvc.perform(multipart("/api/files")
                        .file(new MockMultipartFile("file", "resume.DOC", "application/msword", new byte[]{3, 4})))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.filename").value(org.hamcrest.Matchers.endsWith(".doc")));

        try (var storedFiles = Files.list(storageDirectory)) {
            assertEquals(2, storedFiles.count());
        }
    }

    @Test
    void rejectsMissingFileWithExplanation() throws Exception {
        mockMvc.perform(multipart("/api/files"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("A file must be provided in the 'file' field."));
        assertFalse(Files.exists(storageDirectory));
    }

    @Test
    void rejectsEmptyFileWithExplanation() throws Exception {
        mockMvc.perform(multipart("/api/files")
                        .file(new MockMultipartFile("file", "empty.pdf", "application/pdf", new byte[0])))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("The uploaded file must not be empty."));
        assertFalse(Files.exists(storageDirectory));
    }

    @Test
    void rejectsUnsupportedExtensionWithExplanation() throws Exception {
        mockMvc.perform(multipart("/api/files")
                        .file(new MockMultipartFile("file", "resume.docx", MediaType.APPLICATION_OCTET_STREAM_VALUE, new byte[]{1})))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Only .pdf and .doc files are supported."));
        assertFalse(Files.exists(storageDirectory));
    }

    @Test
    void reportsStorageFailuresAsServerErrors() throws Exception {
        Path blockingFile = temporaryDirectory.resolve("not-a-directory");
        Files.write(blockingFile, new byte[]{1});
        DocumentStorageService failingStorage = new DocumentStorageService(blockingFile.resolve("files"));
        mockMvc = MockMvcBuilders.standaloneSetup(new DocumentUploadController(failingStorage))
                .setControllerAdvice(new ApiExceptionHandler())
                .build();

        mockMvc.perform(multipart("/api/files")
                        .file(new MockMultipartFile("file", "resume.pdf", "application/pdf", new byte[]{1})))
                .andExpect(status().isInternalServerError())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("The uploaded file could not be stored."));
    }
}
