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
 * What calling a tool does to the world outside the model, so a client can decide whether to ask
 * first and a server can leave out what it must not do.
 *
 * <p>An MCP server reports it as the tool's annotations ({@code readOnlyHint}, {@code
 * destructiveHint}); {@link #UNSTATED}, the default, reports nothing.
 */
public enum ToolEffect {
  /** Nothing is said about the tool; clients assume the worst. */
  UNSTATED,
  /** The tool only reads. */
  READS,
  /** The tool adds or changes something, and loses nothing that was there. */
  WRITES,
  /** The tool can delete or overwrite something. */
  DESTROYS;

  /**
   * Whether the tool may run where nothing is to be changed.
   *
   * @return {@code true} only for {@link #READS}
   */
  public boolean readOnly() {
    return this == READS;
  }
}
