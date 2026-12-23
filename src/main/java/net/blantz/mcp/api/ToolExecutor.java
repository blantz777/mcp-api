/*
 * Copyright (C) 2026 Brian Lantz
 *
 * This library is free software: you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation, either version 3 of the License, or (at your option) any
 * later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 *
 * You should have received a copy of the GNU Lesser General Public License along
 * with this library. If not, see <https://www.gnu.org/licenses/>.
 */
package net.blantz.mcp.api;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import org.jspecify.annotations.Nullable;

/**
 * Executes a {@link ToolDefinition} and returns MCP content blocks.
 *
 * <p>Equivalent to {@code BiFunction<JsonNode, String, ArrayNode>} but declares {@code throws
 * Exception} so implementations can propagate checked exceptions without wrapping.
 *
 * <p>Typical usage as a lambda in {@link ToolDefinition#of}:
 *
 * <pre>
 * (args, memoryKey) -&gt; {
 *     String input = args.path("param").asText();
 *     // ... business logic ...
 *     JsonNodeFactory f = JsonNodeFactory.instance;
 *     return f.arrayNode().add(
 *         f.objectNode().put("type", "text").put("text", "Result: " + input));
 * }
 * </pre>
 */
@FunctionalInterface
public interface ToolExecutor {

  /**
   * Executes the tool with the supplied arguments and returns MCP content blocks.
   *
   * @param arguments JSON object of tool arguments from the MCP {@code tools/call} request
   * @param memoryKey session key for sub-agent chat-memory continuity, or {@code null} when the
   *     caller keeps no chat memory
   * @return MCP content-block array containing one or more content objects (e.g. {@code
   *     [{"type":"text","text":"..."}]})
   * @throws Exception if the tool fails; the transport layer will convert this to a tool-result
   *     response with {@code isError: true}
   */
  ArrayNode execute(JsonNode arguments, @Nullable String memoryKey) throws Exception;
}
