# mcp-api

`net.blantz:mcp-api` — the framework-free tool model shared by the MCP libraries and the services
that define tools. Plain Java, usable from Java 17 on (built on Java 27 with `--release 17`); its only dependency is Jackson (`jackson-databind`, exposed as
`api`, for the JSON arguments and content blocks).

A tool is described once, with this model, and then served or consumed through MCP by the other
libraries:

```
mcp-api ──► mcpserver  (serves ToolDefinitions over MCP: Ai-router, git-agent, mcpsample)
   └──────► mcpclient  (turns a remote server's tools back into ToolDefinitions: Ai-router)
```

| Type | What it is |
|---|---|
| `ToolDefinition` | One tool: `name`, LLM-facing `description`, ordered `parameters`, a prompt `matcher` predicate (`hasTool(prompt)`), the `executor`, `needsNarration`, and `source` (the server that owns it; `"internal"` by default). `executeTool(arguments, memoryKey)` runs it and returns MCP content blocks. Built with `ToolDefinition.of(...)` |
| `ToolParameter` | Record `(name, description, optional, type)`; `Type` is `STRING`, `INTEGER`, `NUMBER` or `BOOLEAN` (`jsonName()` / `fromJson()` map to JSON Schema; anything unknown reads as `STRING`). Short constructors default to a required string |
| `ToolExecutor` | Functional interface `(JsonNode arguments, String memoryKey) → ArrayNode` content blocks; may throw checked exceptions |
| `ToolEffect` | What calling a tool does: `UNSTATED` (the default), `READS`, `WRITES` or `DESTROYS`; `readOnly()` is true only for `READS`. `ToolDefinition.effect()` reports it, `withEffect(...)` or the seven-argument constructor sets it. mcpserver reports it as the tool's MCP annotations, and a server can leave out the tools it must not offer (forgejo-mcp's read-only mode) |
| `ToolErrors` | Marks a result as a tool error without changing the return type: `errorContent(message)` builds a text block flagged `isError`, and `takeError(content)` strips the flag and reports whether it was set (mcpserver turns that into the MCP result's `isError: true`) |

```java
ToolDefinition weather = ToolDefinition.of(
    "get_weather_forecast",
    "Use this when the user asks for a weather forecast.",
    List.of(new ToolParameter("location", "City or region name.")),
    prompt -> prompt.toLowerCase().contains("weather"),
    (args, key) -> fetchWeatherContent(args));
```

## Build

```bash
./gradlew check                # Spotless, PMD 7.29.0, tests, JaCoCo LINE+BRANCH >= 95%
```

Build it with everything that uses it through the composite build: `cd ~/git/ai/cluster-build &&
./check-all.sh mcp-api` (mcp-api, mcpclient, mcpserver, mcpsample, git-agent, Ai-router — they get
this source directly). Built on its own, a consumer resolves the release `net.blantz:mcp-api:1.0.2` from
Maven Central. The current `-SNAPSHOT` is in the `ai` org's Maven registry on Forgejo, where CI
publishes it after a passing push to master (`./gradlew publishLibraries` in cluster-build
publishes by hand); releases are cut with cluster-build's `ops/release`.

It keeps a self-contained build (its own PMD ruleset, no `build-logic` plugin) so it can be reused
outside this cluster.

## Licence

This library is licensed under the GNU Lesser General Public License, version 3 or later (LGPL-3.0-or-later). See [COPYING.LESSER](COPYING.LESSER), which adds to the GNU General Public License in [COPYING](COPYING).
