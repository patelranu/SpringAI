# Spec Delta

## MODIFIED Requirements

### Requirement: Upload supported documents
The system SHALL accept a non-empty PDF or DOC file submitted as a multipart upload, store it directly under the project's `src/main/resources` directory, and return a success response identifying the stored file.

#### Scenario: Upload a PDF
- **WHEN** a client submits a non-empty file with a `.pdf` extension
- **THEN** the system stores the file under `src/main/resources` and returns a success response identifying it

#### Scenario: Upload a DOC with uppercase extension
- **WHEN** a client submits a non-empty file with a `.DOC` extension
- **THEN** the system stores the file under `src/main/resources` and returns a success response identifying it
