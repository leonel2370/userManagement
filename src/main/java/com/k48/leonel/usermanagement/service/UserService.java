package com.k48.leonel.usermanagement.service;

import com.k48.leonel.usermanagement.dto.UserDto;
import com.k48.leonel.usermanagement.dto.UserDtoRequest;
import com.k48.leonel.usermanagement.entity.User;
import com.k48.leonel.usermanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

public interface UserService {

    UserDto createUser(UserDtoRequest user);
     UserDto getUserById(Long id);

     List<UserDto> getAllUsers();

    UserDto UpdateUser(UserDto userdto);

     void deleteUser(Long id);

}
