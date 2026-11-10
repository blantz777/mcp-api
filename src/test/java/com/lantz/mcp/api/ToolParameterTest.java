package com.lantz.mcp.api;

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
