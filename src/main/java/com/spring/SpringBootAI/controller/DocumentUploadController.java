package com.spring.SpringBootAI.controller;

import com.spring.SpringBootAI.model.UploadResponse;
import com.spring.SpringBootAI.service.DocumentStorageService;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
public class DocumentUploadController {
    private final DocumentStorageService storageService;

    public DocumentUploadController(DocumentStorageService storageService) {
        this.storageService = storageService;
    }

    @Operation(
            summary = "Upload a PDF or DOC file",
            description = "Accepts a non-empty PDF or DOC file and stores it in the document storage directory.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "File uploaded successfully",
                    content = @io.swagger.v3.oas.annotations.media.Content(
                            schema = @Schema(implementation = UploadResponse.class))),
            @ApiResponse(responseCode = "400", description = "The file is missing, empty, or unsupported"),
            @ApiResponse(responseCode = "500", description = "The file could not be stored")
    })
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UploadResponse> upload(
            @RequestPart("file") MultipartFile file) {
        String storedFilename = storageService.store(file);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new UploadResponse("File uploaded successfully.", storedFilename));
    }
}
