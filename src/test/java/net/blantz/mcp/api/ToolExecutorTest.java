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
import org.junit.jupiter.api.Test;

class ToolExecutorTest {

  @Test
  void canBeUsedAsLambda() throws Exception {
    var f = JsonNodeFactory.instance;
    ToolExecutor exec =
        (args, key) -> f.arrayNode().add(f.objectNode().put("type", "text").put("text", key));

    var result = exec.execute(f.objectNode(), "test-key");
    assertThat(result.get(0).path("text").asText()).isEqualTo("test-key");
  }
}
