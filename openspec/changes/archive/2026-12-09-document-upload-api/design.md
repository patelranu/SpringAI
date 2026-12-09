# Design

## Context

The application is a Spring Boot MVC service with existing REST endpoints under `/api`. It has no upload-storage abstraction, and its current dependencies do not include OpenAPI UI support. The required behavior is defined in `specs/document-upload/spec.md` and `specs/api-documentation/spec.md`.

## Goals / Non-Goals

**Goals:**
- Keep HTTP handling, upload validation, and filesystem writes separated and testable.
- Make the storage directory writable and resolvable at runtime, including when the app is packaged.
- Expose a usable multipart upload operation in Swagger UI.

**Non-Goals:**
- Persisting document metadata in a database.
- Serving, previewing, or deleting uploaded documents.
- Inspecting document contents to verify their actual file format.

## Decisions

- **Use `POST /api/files` with a multipart `file` field.** This matches the existing `/api` route convention and is directly usable from browser clients and Swagger UI. A JSON/base64 upload would add encoding overhead and is less suitable for files.
- **Keep storage on the filesystem at `resource/file` relative to the application working directory.** Resolve and create the directory at upload time rather than writing into the classpath or packaged JAR, which may be read-only or unavailable after deployment. Keep the directory configurable with a default of `resource/file` so deployments can choose a writable location without changing API behavior.
- **Validate the original filename's extension case-insensitively and reject absent or zero-byte files before writing.** This matches the specified policy. Normalize the extracted extension and never use the client-supplied path as a destination path.
- **Generate a unique stored filename while preserving the validated extension.** This prevents path traversal and accidental overwrites when clients upload files with the same name. Return the stored filename in the success result rather than exposing a server filesystem path.
- **Use a dedicated storage service and explicit client-error responses.** The controller handles the multipart HTTP contract; the service handles validation and writes. Map invalid/missing/empty uploads to a 4xx response, while filesystem failures remain server errors.
- **Add a Springdoc OpenAPI UI dependency compatible with the project's Spring Boot version.** Use its generated MVC documentation and Swagger UI rather than maintaining a separate static API description. The upload operation must be represented as multipart binary input.

## Risks / Trade-offs

- **Extension validation does not establish that file contents are a valid PDF or DOC** → This intentionally follows the requested extension-based rule; content inspection can be added as a separate requirement if needed.
- **Local filesystem storage is instance-specific and requires write permissions** → Create the configured directory when needed, document the default location, and surface write failures as server errors.
- **A configured storage path can be misconfigured or unwritable** → Validate filesystem operations at upload time and do not report success unless the write completes.

## Migration Plan

No existing data or API contract needs migration. Deploy the application with a writable working directory (or configure the storage directory), then use Swagger UI to exercise the new operation. Rolling back the application removes the endpoint but leaves already uploaded files untouched.
