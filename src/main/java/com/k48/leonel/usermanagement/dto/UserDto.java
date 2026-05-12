package com.k48.leonel.usermanagement.dto;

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
        private String firstname;
        private String lastname;
        private String email;
}