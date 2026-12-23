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

/**
 * Describes a single input parameter of a {@link ToolDefinition}.
 *
 * <p>Maps directly to one entry in the MCP {@code inputSchema.properties} object, with {@code
 * optional} controlling whether the name is also added to {@code inputSchema.required}:
 *
 * <pre>
 * "properties": {
 *   "prompt": { "type": "string", "description": "Detailed image description." }
 * },
 * "required": ["prompt"]
 * </pre>
 *
 * @param name the parameter name as it appears in the MCP {@code inputSchema} and in the {@code
 *     arguments} JSON sent by {@code tools/call}
 * @param description human-readable description shown to the LLM so it knows what value to supply;
 *     may be {@code null} or blank to omit the field
 * @param optional {@code true} if the model/client may omit this argument; {@code false} (the
 *     default via the two-argument constructor) if it must always be supplied. Only affects what is
 *     advertised in the tool's schema — it does not change how the executor reads {@code args}; an
 *     executor for an optional parameter must itself supply a fallback when the value is absent
 *     (e.g. {@code args.path(name).asText("default")}) rather than treating absence as an error.
 * @param type the JSON Schema type advertised for the value; {@link Type#STRING} unless given
 */
public record ToolParameter(String name, String description, boolean optional, Type type) {

  /** JSON Schema primitive types a tool parameter can declare. */
  public enum Type {
    /** {@code "string"} */
    STRING("string"),
    /** {@code "integer"} */
    INTEGER("integer"),
    /** {@code "number"} */
    NUMBER("number"),
    /** {@code "boolean"} */
    BOOLEAN("boolean");

    private final String jsonName;

    Type(final String jsonName) {
      this.jsonName = jsonName;
    }

    /**
     * The type's name in JSON Schema.
     *
     * @return e.g. {@code "integer"}
     */
    public String jsonName() {
      return jsonName;
    }

    /**
     * Maps a JSON Schema type name to a {@code Type}; anything unknown (arrays, objects, missing)
     * maps to {@link #STRING}, which every client can fill in.
     *
     * @param jsonName a JSON Schema type name, or {@code null}
     * @return the matching type
     */
    public static Type fromJson(final String jsonName) {
      return java.util.Arrays.stream(values())
          .filter(t -> t.jsonName.equals(jsonName))
          .findFirst()
          .orElse(STRING);
    }
  }

  /**
   * Canonical constructor; a {@code null} type means {@link Type#STRING}.
   *
   * @param name the parameter name
   * @param description human-readable description shown to the LLM
   * @param optional whether the argument may be omitted
   * @param type the JSON Schema type, or {@code null} for string
   */
  public ToolParameter {
    type = type == null ? Type.STRING : type; // NOPMD - UnusedAssignment: compact-constructor field
  }

  /**
   * A string parameter.
   *
   * @param name the parameter name
   * @param description human-readable description shown to the LLM
   * @param optional whether the argument may be omitted
   */
  public ToolParameter(final String name, final String description, final boolean optional) {
    this(name, description, optional, Type.STRING);
  }

  /**
   * Convenience constructor for a required parameter — equivalent to {@code new ToolParameter(name,
   * description, false)}.
   *
   * @param name the parameter name
   * @param description human-readable description shown to the LLM
   */
  public ToolParameter(final String name, final String description) {
    this(name, description, false);
  }
}
