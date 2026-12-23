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
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.jspecify.annotations.Nullable;

/**
 * Carries a tool's error status through the content-block {@link ArrayNode} that {@link
 * ToolDefinition#executeTool} returns, which has no field of its own for it.
 *
 * <p>A failed tool returns a text block marked with {@value #FLAG}. The MCP server strips the mark
 * and sets the MCP result's {@code isError} instead, so a relayed external tool's failure reaches
 * the caller as a failure rather than as ordinary text.
 */
public final class ToolErrors {

  /** Field set to {@code true} on a content block that reports a tool failure. */
  public static final String FLAG = "isError";

  private ToolErrors() {}

  /**
   * Builds a content array holding one text block marked as an error.
   *
   * @param message the error text shown to the caller
   * @return the content array
   */
  public static ArrayNode errorContent(final String message) {
    final JsonNodeFactory factory = JsonNodeFactory.instance;
    final ObjectNode block =
        factory.objectNode().put("type", "text").put("text", message).put(FLAG, true);
    return factory.arrayNode().add(block);
  }

  /**
   * Removes the error mark from every block and reports whether any block carried it.
   *
   * @param content the tool's content blocks; may be {@code null}
   * @return {@code true} when the content reported a tool failure
   */
  public static boolean takeError(final @Nullable ArrayNode content) {
    boolean error = false;
    if (content != null) {
      for (final JsonNode block : content) {
        if (block instanceof ObjectNode obj && obj.path(FLAG).asBoolean(false)) {
          obj.remove(FLAG);
          error = true;
        }
      }
    }
    return error;
  }
}
