# document-upload Specification

## Purpose

Allows API users to upload non-empty PDF and DOC documents and have accepted files saved to the application's document storage location.

## Requirements

### Requirement: Upload supported documents
The system SHALL accept a non-empty PDF or DOC file submitted as a multipart upload, store it directly under the project's `src/main/resources` directory, and return a success response identifying the stored file.

#### Scenario: Upload a PDF
- **WHEN** a client submits a non-empty file with a `.pdf` extension
- **THEN** the system stores the file under `src/main/resources` and returns a success response identifying it

#### Scenario: Upload a DOC with uppercase extension
- **WHEN** a client submits a non-empty file with a `.DOC` extension
- **THEN** the system stores the file under `src/main/resources` and returns a success response identifying it

### Requirement: Reject empty or missing uploads
The system SHALL reject a missing or zero-byte upload with a client error and an explanatory response.

#### Scenario: Upload an empty file
- **WHEN** a client submits a file containing zero bytes
- **THEN** the system rejects the request with a client error and does not store a file

#### Scenario: Omit the uploaded file
- **WHEN** a client submits an upload request without a file
- **THEN** the system rejects the request with a client error and identifies the missing file

### Requirement: Reject unsupported document extensions
The system SHALL accept only files whose filename ends in `.pdf` or `.doc`, without regard to extension letter case.

#### Scenario: Upload an unsupported extension
- **WHEN** a client submits a non-empty file with an extension other than `.pdf` or `.doc`
- **THEN** the system rejects the request with a client error and does not store a file
