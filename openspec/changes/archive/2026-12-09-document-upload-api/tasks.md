# Tasks

## 1. API documentation setup

- [x] 1.1 Add a Springdoc OpenAPI UI dependency compatible with the project's Spring Boot version and verify it resolves with `.\gradlew.bat compileJava`.

## 2. File storage and validation

- [x] 2.1 Implement filesystem storage using a configurable directory defaulting to `resource/file`, and verify successful writes create the directory and stored files in a temporary-directory test.
- [x] 2.2 Validate missing, empty, and unsupported-extension uploads before writing; verify unit tests cover `.pdf` and `.doc` case-insensitively and confirm invalid uploads leave storage unchanged.
- [x] 2.3 Generate safe unique stored filenames that preserve the allowed extension; verify repeated original filenames do not overwrite files and client-supplied path segments are not used in the destination.

## 3. Upload endpoint

- [x] 3.1 Add `POST /api/files` with a multipart `file` field and a success response identifying the stored filename; verify a controller test uploads a valid PDF and DOC.
- [x] 3.2 Map invalid and missing uploads to explanatory client-error responses and filesystem failures to server errors; verify endpoint tests cover each response and ensure rejected requests do not create files.
- [x] 3.3 Describe the multipart upload operation and its input/output in generated OpenAPI metadata; verify Swagger UI loads and the OpenAPI document exposes the file field as multipart binary input.

## 4. Integration verification

- [x] 4.1 Run `.\gradlew.bat test` and verify the full suite passes with the upload endpoint and Swagger UI enabled.
