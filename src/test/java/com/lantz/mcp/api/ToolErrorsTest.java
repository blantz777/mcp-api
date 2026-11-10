package com.lantz.mcp.api;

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
