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

  @Test
  void effectIsUnstatedUntilGiven() {
    final ToolExecutor executor = (args, key) -> JsonNodeFactory.instance.arrayNode();
    final Predicate<String> matcher = p -> true;
    final ToolDefinition def =
        ToolDefinition.of("t", "d", List.of(new ToolParameter("a", "b")), matcher, executor, "srv");
    assertThat(def.effect()).isEqualTo(ToolEffect.UNSTATED);

    final ToolDefinition reads = def.withEffect(ToolEffect.READS);
    assertThat(reads.effect()).isEqualTo(ToolEffect.READS);
    assertThat(reads.name()).isEqualTo("t");
    assertThat(reads.description()).isEqualTo("d");
    assertThat(reads.parameters()).containsExactly(new ToolParameter("a", "b"));
    assertThat(reads.matcher()).isSameAs(matcher);
    assertThat(reads.executor()).isSameAs(executor);
    assertThat(reads.source()).isEqualTo("srv");
    assertThat(def.effect()).isEqualTo(ToolEffect.UNSTATED);
  }

  @Test
  void onlyReadingIsReadOnly() {
    assertThat(ToolEffect.READS.readOnly()).isTrue();
    assertThat(ToolEffect.WRITES.readOnly()).isFalse();
    assertThat(ToolEffect.DESTROYS.readOnly()).isFalse();
    assertThat(ToolEffect.UNSTATED.readOnly()).isFalse();
  }
}
