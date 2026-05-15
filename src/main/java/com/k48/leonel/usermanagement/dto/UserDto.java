package com.k48.leonel.usermanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * DTO for {@link com.k48.leonel.usermanagement.entity.User}
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Setter
public class UserDto{
        private Long id;
        @NotEmpty
        private String firstname;
        @NotEmpty
        private String lastname;
        @Email
        @NotEmpty
        private String email;
}