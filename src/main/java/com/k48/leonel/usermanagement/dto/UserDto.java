package com.k48.leonel.usermanagement.dto;

import java.io.Serializable;

/**
 * DTO for {@link com.k48.leonel.usermanagement.entity.User}
 */
public record UserDto(Long id, String firstname, String lastname, String email) implements Serializable {
}