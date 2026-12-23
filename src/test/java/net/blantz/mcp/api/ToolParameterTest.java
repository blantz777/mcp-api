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

import org.junit.jupiter.api.Test;

class ToolParameterTest {

  @Test
  void constructorsDefaultToARequiredStringParameter() {
    assertThat(new ToolParameter("q", "query").type()).isEqualTo(ToolParameter.Type.STRING);
    assertThat(new ToolParameter("q", "query").optional()).isFalse();
    assertThat(new ToolParameter("q", "query", true).type()).isEqualTo(ToolParameter.Type.STRING);
    assertThat(new ToolParameter("q", "query", true, null).type())
        .isEqualTo(ToolParameter.Type.STRING);
    assertThat(new ToolParameter("n", "count", false, ToolParameter.Type.INTEGER).type())
        .isEqualTo(ToolParameter.Type.INTEGER);
  }

  @Test
  void typesMapToAndFromJsonSchemaNames() {
    for (ToolParameter.Type t : ToolParameter.Type.values()) {
      assertThat(ToolParameter.Type.fromJson(t.jsonName())).isEqualTo(t);
    }
    assertThat(ToolParameter.Type.NUMBER.jsonName()).isEqualTo("number");
    assertThat(ToolParameter.Type.fromJson("array")).isEqualTo(ToolParameter.Type.STRING);
    assertThat(ToolParameter.Type.fromJson(null)).isEqualTo(ToolParameter.Type.STRING);
  }
}
