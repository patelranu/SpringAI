# Design

## Context

The project keeps OpenSpec configuration and change artifacts in `openspec/`. This guide is for contributors using the repository's spec-driven workflow, including Windows users and AI assistants that expose `/opsx:*` commands.

## Goals / Non-Goals

**Goals:**
- Make setup and the normal change lifecycle discoverable from the repository root.
- Distinguish terminal CLI commands from assistant workflow commands.
- Provide practical commands and link to authoritative documentation.

**Non-Goals:**
- Replacing the official OpenSpec CLI reference.
- Cataloging every command or every assistant integration.
- Changing project configuration or application behavior.

## Decisions

- Put the guide at the repository root so contributors can find it without knowing the `openspec/` layout.
- Organize it as prerequisites and installation, project setup, day-to-day workflow, and references.
- Include Windows PowerShell installation examples and the npm option with its Node.js prerequisite; point to official docs for other installation methods.
- Include only commands required for the setup-to-archive lifecycle, clearly labeling CLI commands versus assistant slash commands.
- Keep the change documentation-only and use `skip_specs: true`.

## Risks / Trade-offs

- OpenSpec command names and installation methods can change → Link to official docs and identify assistant command names as integration/version dependent.
- “All necessary commands” can be mistaken for an exhaustive CLI catalog → Cover the practical lifecycle and link to the full reference.

## Migration Plan

No migration is required. Add the guide as a standalone Markdown file and refresh version-sensitive instructions when the project updates OpenSpec.
