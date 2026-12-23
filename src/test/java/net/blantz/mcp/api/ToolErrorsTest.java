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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import org.junit.jupiter.api.Test;

class ToolErrorsTest {

  @Test
  void errorContentIsMarkedAndTakeErrorStripsTheMark() {
    final ArrayNode content = ToolErrors.errorContent("boom");
    assertEquals("boom", content.get(0).path("text").asText());
    assertTrue(ToolErrors.takeError(content));
    assertFalse(content.get(0).has(ToolErrors.FLAG));
    assertFalse(ToolErrors.takeError(content));
  }

  @Test
  void unmarkedNonObjectAndNullContentAreNotErrors() {
    final JsonNodeFactory f = JsonNodeFactory.instance;
    final ArrayNode content =
        f.arrayNode()
            .add(f.objectNode().put("type", "text").put("text", "ok"))
            .add(f.objectNode().put(ToolErrors.FLAG, false))
            .add("plain");
    assertFalse(ToolErrors.takeError(content));
    assertFalse(ToolErrors.takeError(null));
  }
}
