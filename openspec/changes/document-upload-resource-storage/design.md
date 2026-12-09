# Design

## Context

The upload service currently resolves a configurable path relative to the process working directory and performs validation inline. See `proposal.md` for the requested destination and package separation. The updated destination requirement is in `specs/document-upload/spec.md`.

## Goals / Non-Goals

**Goals:**
- Keep the configured default destination aligned with `src/main/resources`.
- Move upload filename and empty-file checks, including their validation exception, into the `validation` package.
- Preserve the multipart API and generated safe filenames.

**Non-Goals:**
- Moving previously uploaded files.
- Changing the endpoint contract, allowed file types, or API responses.
- Providing persistent storage for packaged or deployed JARs.

## Decisions

- **Use the existing storage-location property with `src/main/resources` as its default and configured value.** The directory is relative to the process working directory, which keeps the existing storage approach while targeting the project resources directory during local development. A separate `resource/file` or `resources/file` subdirectory will not be created.
- **Introduce a dedicated upload validator in the `validation` package.** It will reject missing/empty uploads and unsupported filename extensions, and return the normalized allowed extension for safe filename generation. The storage service remains responsible for creating directories and writing data. Keeping validation as a separate unit allows direct tests and avoids mixing HTTP input rules with filesystem operations.
- **Place the validation exception in the same package and update its consumers.** The REST advice maps that exception to the existing 400 response; storage I/O errors remain server errors.
- **Keep generated UUID filenames and do not use client filenames as storage paths.** This preserves current collision and traversal protections and maintains the existing response contract.

## Risks / Trade-offs

- **A packaged JAR commonly has no writable `src/main/resources` directory, and writes to source resources may not be included in the running classpath** → This change targets the requested project checkout path only; run from a writable checkout. Packaged deployments should configure a writable external path using the existing storage-location property.
- **Changing the destination leaves older uploads in their original location** → Do not move or delete existing files; new uploads use the configured destination.
- **A property may point to a missing or unwritable directory** → Continue creating the target directory on demand and return a server error when the write fails.

## Migration Plan

No data migration is performed. New uploads use `src/main/resources` by default; existing files remain where they are. Deployments that run from a packaged JAR should set the storage-location property to a writable external directory. Rollback restores the prior code and property setting; uploaded files are not moved or deleted.
