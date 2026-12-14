# OpenSpec: How to Install and Use

This guide covers installing OpenSpec, setting it up for this repository, and using it to plan and deliver a change.

## 1. Install OpenSpec

### Windows PowerShell

Install the standalone CLI using the official installer:

```powershell
irm https://openspec.dev/cli/install.ps1 | iex
```

Alternatively, install through npm. This requires Node.js 22.20.0 or newer:

```powershell
npm install -g @fission-ai/openspec@latest
```

Check that the CLI is available:

```powershell
openspec --version
```

See the [official installation guide](https://openspec.dev/docs/installation) for macOS, Linux, Homebrew, and other options.

## 2. Initialize OpenSpec for a Project

From the project root, run:

```powershell
openspec init
```

Follow the prompts to select your AI coding tool. Initialization sets up the OpenSpec directory and, where supported, installs the assistant workflow instructions. To refresh integration instructions later, run:

```powershell
openspec update
```

OpenSpec artifacts for this repository are stored under `openspec/`. The project uses the `spec-driven` schema.

## 3. Propose a Change

Use your assistant's proposal workflow to describe what you want to build:

```text
/opsx:propose Add a short summary of the change
```

For example:

```text
/opsx:propose Add conversation memory to the chat API
```

Review the proposal, requirements and scenarios, design, and task checklist before implementation. Ask the assistant to revise them if the scope or behavior is incorrect.

Useful terminal commands for inspecting a change:

```powershell
openspec list
openspec status --change <change-name>
openspec show <change-name>
```

## 4. Implement the Approved Change

Ask the assistant to implement the proposal tasks:

```text
/opsx:apply
```

If there is more than one active change, specify its name when prompted or use the assistant integration's syntax for selecting a change. The assistant should implement the pending tasks, run relevant tests, and update task checkboxes.

To see detailed apply instructions from the CLI:

```powershell
openspec instructions apply --change <change-name>
```

## 5. Validate and Archive

Validate a change before archiving:

```powershell
openspec validate <change-name>
```

When implementation is complete, archive it through the assistant:

```text
/opsx:archive
```

The archive workflow moves the completed change into `openspec/changes/archive/` and updates the main specifications. Validate the repository specs afterward:

```powershell
openspec validate --all
```

## Command Quick Reference

| Purpose | Command |
|---|---|
| Install OpenSpec integration in a project | `openspec init` |
| Refresh installed assistant instructions | `openspec update` |
| List changes | `openspec list` |
| Check a change's artifacts and tasks | `openspec status --change <change-name>` |
| Read a change | `openspec show <change-name>` |
| Get apply instructions | `openspec instructions apply --change <change-name>` |
| Validate one change | `openspec validate <change-name>` |
| Validate all specs and changes | `openspec validate --all` |
| Start a proposal | `/opsx:propose <description>` |
| Implement a proposal | `/opsx:apply` |
| Archive a completed change | `/opsx:archive` |

`/opsx:*` entries are assistant workflow commands, not PowerShell commands. Names and syntax can vary by AI tool or OpenSpec integration version. OpenSpec installations may also expose equivalent `/openspec-*` skills. Use the commands printed by `openspec init` for your tool.

## Official References

- [OpenSpec documentation](https://openspec.dev/docs)
- [Quickstart](https://openspec.dev/docs/quickstart)
- [CLI reference](https://openspec.dev/docs/cli)
- [Supported AI tools](https://openspec.dev/docs/supported-tools)
