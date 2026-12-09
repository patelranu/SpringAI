package com.spring.SpringBootAI.validation;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UploadFileValidatorTests {
    private final UploadFileValidator validator = new UploadFileValidator();

    @Test
    void acceptsPdfAndDocExtensionsRegardlessOfCase() {
        assertEquals(".pdf", validator.validate(file("resume.pdf")));
        assertEquals(".doc", validator.validate(file("resume.doc")));
        assertEquals(".pdf", validator.validate(file("resume.PDF")));
        assertEquals(".doc", validator.validate(file("resume.DOC")));
    }

    @Test
    void rejectsMissingOrEmptyFiles() {
        assertThrows(UploadValidationException.class, () -> validator.validate(null));
        assertThrows(UploadValidationException.class,
                () -> validator.validate(new MockMultipartFile("file", "empty.pdf", "application/pdf", new byte[0])));
    }

    @Test
    void rejectsUnsupportedExtensions() {
        assertThrows(UploadValidationException.class, () -> validator.validate(file("resume.docx")));
        assertThrows(UploadValidationException.class, () -> validator.validate(file("resume.txt")));
        assertThrows(UploadValidationException.class, () -> validator.validate(file("resume")));
    }

    private static MockMultipartFile file(String filename) {
        return new MockMultipartFile("file", filename, "application/octet-stream", new byte[]{1});
    }
}
