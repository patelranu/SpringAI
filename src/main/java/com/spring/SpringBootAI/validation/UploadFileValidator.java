package com.spring.SpringBootAI.validation;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.Locale;

@Component
public class UploadFileValidator {
    public String validate(MultipartFile file) {
        if (file == null) {
            throw new UploadValidationException("A file must be provided.");
        }
        if (file.isEmpty()) {
            throw new UploadValidationException("The uploaded file must not be empty.");
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null) {
            throw new UploadValidationException("The uploaded file must have a .pdf or .doc filename.");
        }

        int extensionIndex = originalFilename.lastIndexOf('.');
        String extension = extensionIndex < 0
                ? ""
                : originalFilename.substring(extensionIndex).toLowerCase(Locale.ROOT);
        if (!extension.equals(".pdf") && !extension.equals(".doc")) {
            throw new UploadValidationException("Only .pdf and .doc files are supported.");
        }
        return extension;
    }
}
