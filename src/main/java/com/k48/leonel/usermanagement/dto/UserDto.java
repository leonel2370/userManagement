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
        @NotEmpty( message = "user fist name should be null or empty")
        private String firstname;
        @NotEmpty(message =  "user name should not be null")
        private String lastname;
        @Email(message = " email should be a valid format")
        @NotEmpty(message = " email address should not be null or empty")
        private String email;
}