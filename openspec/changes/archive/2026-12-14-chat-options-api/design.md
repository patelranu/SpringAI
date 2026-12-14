# Design

## Context

The application already exposes chat operations through `ChatController` and builds one `ChatClient` with the configured Spring AI model. The new operation should follow that structure while applying generation options only to its own prompt.

## Goals / Non-Goals

**Goals:**
- Add the `chatOption(String message)` controller method at `GET /api/chat/option`.
- Apply request-level temperature and maximum-token options using Spring AI.
- Make both option values configurable through `app.chat.temperature` and `app.chat.max-tokens`, with defaults of `0.7` and `1000`.
- Document the operation through the existing Swagger UI.

**Non-Goals:**
- Changing the existing `/api/chat` or `/api/chat/default-advisor` operations.
- Allowing callers to choose arbitrary model options on each request.
- Changing the chat model, system prompt, response format, or error handling.

## Decisions

- **Use the existing GET/query-parameter convention.** The new route accepts `msg`, consistent with the current chat routes, while the Java handler is named `chatOption` and receives the message as a `String`.
- **Apply options on the individual prompt.** Build Spring AI chat options from the configured temperature and maximum-token settings and attach them to this operation's prompt. This avoids changing the shared `ChatClient` defaults or affecting other endpoints.
- **Keep the values configurable through custom application properties.** Bind `app.chat.temperature` (default `0.7`) and `app.chat.max-tokens` (default `1000`) for local/provider-specific tuning without expanding the public API. Use Spring's relaxed property binding so the token setting can also be supplied as `app.chat.maxTokens`.
- **Retain normal `ChatClient` behavior otherwise.** The operation supplies the user message and returns the model response content, inheriting the existing client configuration and system prompt.

## Risks / Trade-offs

- **Model providers can interpret or constrain generation options differently** → Use Spring AI's standard chat options and document that provider limits may apply.
- **The proposed default values may not suit every model** → Keep them configurable and verify that the configured Ollama model accepts the options during implementation.
- **GET exposes the message in the URL** → This follows existing chat API behavior; switching to a POST body is outside this change.

## Migration Plan

No migration is required. Add `app.chat.temperature=0.7` and `app.chat.max-tokens=1000` as defaults so existing settings and endpoints remain valid. Deployments can override either value using normal Spring configuration.
