# hello-spring-ai-bedrock

Minimal code sample (Kotlin, Spring Boot 4, Spring AI 2) that calls Amazon Bedrock through Spring AI's
Bedrock Converse starter (`DemoApplication`). Not published.

Follow the `zen-of-projects` Skill; this file records only project-specific facts and exceptions.

## Skills

`zen-of-projects`, `zen-of-james`, from the `skills` MCP server. Read the relevant ones before
working.

## MCP

`skills` (https://www.skillsjars.com/mcp) and `javadocs` (https://www.javadocs.dev/mcp), configured
in `.mcp.json` / `.kiro/settings/mcp.json`. Use `javadocs`' `get_latest_version` for version lookups
and its source/doc tools for API questions. In Claude Code these tools are deferred; load them with
ToolSearch before use. `skills` resources are read with `ListMcpResourcesTool` /
`ReadMcpResourceTool` (also deferred) rather than listed as Skills in scheduled/cloud sessions.

## Build & test

- `./gradlew build` (what CI runs, Java 25).
- `./gradlew bootRun` runs the app. It calls Bedrock and needs `AWS_BEARER_TOKEN_BEDROCK`, so it's
  paid and manual only. Never run it in the maintenance routine.

## Maintenance routine

`.factory/MAINTENANCE.md`, run on a schedule configured outside this repo.

## Branches

`main` is the default branch and the only one the maintenance routine maintains. Feature branches (for
example `towl-advisor`) are experiments: don't touch them.
