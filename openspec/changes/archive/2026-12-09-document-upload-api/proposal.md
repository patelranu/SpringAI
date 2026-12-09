# Proposal

## Why

The application has no endpoint for users to upload documents, and no interactive API documentation for trying such an endpoint. This change adds a small, discoverable document-upload API that accepts only non-empty PDF and DOC files and saves them to the requested filesystem location.

## What Changes

- Add a multipart document-upload API that validates the file is present, non-empty, and has a `.pdf` or `.doc` extension.
- Store accepted files under `resource/file` and return a useful upload result.
- Expose the endpoint in Swagger UI so users can inspect and invoke it.

## Capabilities

### New Capabilities

- `document-upload`: Upload, validate, and store PDF/DOC documents through the API.
- `api-documentation`: Expose API operations through an interactive Swagger UI.

### Modified Capabilities

None.

## Impact

- Adds a Spring MVC multipart endpoint and filesystem storage behavior.
- Adds OpenAPI/Swagger UI dependency and configuration.
- Adds API and service tests for valid uploads and rejected files.
