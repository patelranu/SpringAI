# Tasks

## 1. Upload validation package

- [x] 1.1 Move upload validation and its exception into the `validation` package; add validator tests for missing, empty, `.pdf`, `.doc`, uppercase extensions, and unsupported extensions.

## 2. Storage destination

- [x] 2.1 Update the configured default and application property to `src/main/resources`; verify a storage test writes directly into the configured directory without creating an extra subdirectory.
- [x] 2.2 Inject and use the new validator from the storage service while preserving unique safe filenames; verify repeated names do not overwrite existing uploads and invalid files do not create the destination.

## 3. API integration

- [x] 3.1 Update exception handling and controller tests for the relocated validation exception; verify missing, empty, and unsupported uploads still return explanatory 400 responses and storage failures return 500.
- [x] 3.2 Run `.\gradlew.bat test` and verify the upload, Swagger, and full application test suites pass.
