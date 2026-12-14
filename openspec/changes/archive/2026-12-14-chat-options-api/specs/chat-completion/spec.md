# Chat Completion Specification

## Purpose

Provides a chat API operation that generates a response using configured Spring AI temperature and maximum-token options.

## ADDED Requirements

### Requirement: Generate a response with configured chat options
The system SHALL provide `GET /api/chat/option` with a required `msg` query parameter and SHALL return the generated response content using the configured temperature and maximum-token values as request-level Spring AI chat options.

#### Scenario: Submit a message
- **WHEN** a client sends a non-empty `msg` to `/api/chat/option`
- **THEN** the system sends that message to the configured chat model with the configured temperature and maximum-token options and returns the response content

#### Scenario: Use the configured defaults
- **WHEN** the temperature and maximum-token settings are not overridden
- **THEN** the system uses temperature `0.7` and a maximum of `1000` tokens

#### Scenario: Configure custom chat properties
- **WHEN** an operator sets `app.chat.temperature` or `app.chat.max-tokens`
- **THEN** the endpoint uses those configured values as the Spring AI temperature and maximum-token options

#### Scenario: Override chat option settings
- **WHEN** an operator overrides the temperature or maximum-token application setting
- **THEN** the endpoint uses the overridden value for subsequent requests

### Requirement: Preserve existing chat operations
The system SHALL preserve the behavior of existing chat endpoints when the chat-options operation is added.

#### Scenario: Call an existing chat endpoint
- **WHEN** a client calls `/api/chat` or `/api/chat/default-advisor`
- **THEN** the endpoint continues to use its existing prompt and client configuration without the new operation's request-level options
