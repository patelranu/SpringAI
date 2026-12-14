# Tasks

## 1. Chat options endpoint

- [x] 1.1 Add custom `app.chat.temperature` and `app.chat.max-tokens` settings with defaults of `0.7` and `1000`.
- [x] 1.2 Add `chatOption(String message)` at `GET /api/chat/option` and apply the configured values as Spring AI request-level chat options.
- [x] 1.3 Add controller tests verifying the request message and configured options are passed to Spring AI and the response content is returned.

## 2. API documentation and validation

- [x] 2.1 Update the API documentation specification and verify Swagger documents the chat-options endpoint and required `msg` parameter.
- [x] 2.2 Verify existing chat endpoints retain their behavior and run the relevant test suite.
