package com.lantz.mcp.api;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import java.util.List;
import java.util.function.Predicate;
import org.junit.jupiter.api.Test;

class ToolDefinitionAccessorsTest {

  @Test
  void accessorsReturnTheConstructorComponents() {
    final Predicate<String> matcher = p -> p.contains("x");
    final ToolExecutor executor = (args, key) -> JsonNodeFactory.instance.arrayNode();
    final ToolDefinition def =
        ToolDefinition.of("t", "d", List.of(new ToolParameter("a", "b")), matcher, executor, "srv");
    assertThat(def.matcher()).isSameAs(matcher);
    assertThat(def.executor()).isSameAs(executor);
    assertThat(def.source()).isEqualTo("srv");
    assertThat(def.needsNarration()).isFalse();
  }
}
