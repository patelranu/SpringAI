# Proposal

## Why

Uploads currently go to a separate runtime `resource/file` directory, while upload validation is mixed into the storage service. Changing the destination to the project's `src/main/resources` directory and separating validation code will align the upload behavior and make the validation logic easier to find and maintain.

## What Changes

- Change the document upload destination to `src/main/resources`, without creating a separate runtime `resource` directory.
- Move upload-specific validation logic and its related exception into a dedicated validation package.
- Keep the existing multipart endpoint, accepted PDF/DOC extensions, empty-file rejection, and upload response behavior unchanged.
- Document that writing into `src/main/resources` assumes the application runs from a writable project checkout; files are not guaranteed to be writable or persistent when the application is packaged as a JAR.

## Capabilities

### New Capabilities

None.

### Modified Capabilities

- `document-upload`: Change the destination for accepted uploads from `resource/file` to `src/main/resources`.

## Impact

- Updates the upload storage path configuration and filesystem destination.
- Refactors validation code into a dedicated `validation` package.
- Changes where newly uploaded files appear in a development checkout; previously stored files are not moved.
- Does not change the upload endpoint contract or require new dependencies.
