// SPDX-License-Identifier: Apache-2.0
package com.pulse.boundary.dto;

/**
 * DTO for authentication login request.
 */
public record LoginRequest(String username, String password) {
}
