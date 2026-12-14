# Proposal

## Why

The current chat endpoints do not explicitly set generation options per request. A dedicated API method that applies Spring AI temperature and maximum-token options will make response creativity and length predictable without changing existing chat behavior.

## What Changes

- Add `GET /api/chat/option`, accepting the message as the existing `msg` query parameter.
- Implement the endpoint in a controller method named `chatOption(String message)`.
- Apply Spring AI request options for temperature and maximum tokens. Use custom application properties `app.chat.temperature` and `app.chat.max-tokens`, initially defaulting to temperature `0.7` and `1000` maximum tokens.
- Document the new endpoint and its query parameter in Swagger UI.
- Keep existing chat endpoints and their behavior unchanged.

## Capabilities

### New Capabilities

- `chat-completion`: Generate a chat response with configured per-request model options.

### Modified Capabilities

- `api-documentation`: Include the chat-options endpoint in the interactive API documentation.

## Impact

- Adds a chat endpoint and application settings for temperature and maximum tokens.
- Uses Spring AI chat options with the configured model; no dependency changes are expected.
- Does not alter existing endpoints or the configured default system prompt.
