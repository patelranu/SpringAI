# api-documentation Specification

## Purpose

Provides interactive API documentation so users can discover the application's endpoints and invoke supported operations from a browser.

## Requirements

### Requirement: Publish an interactive Swagger UI
The system SHALL provide a browser-accessible Swagger UI that documents the document-upload API and chat APIs, including the chat-options query parameter, and allows users to invoke supported operations.

#### Scenario: Invoke the upload API from Swagger UI
- **WHEN** a user opens Swagger UI and selects the document-upload operation
- **THEN** the UI documents the multipart file input and allows the user to submit an upload request

#### Scenario: Invoke the chat-options API from Swagger UI
- **WHEN** a user opens Swagger UI and selects the chat-options operation
- **THEN** the UI documents the required `msg` query parameter and allows the user to submit a chat request
