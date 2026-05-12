package com.k48.leonel.usermanagement.service.impl;

import com.k48.leonel.usermanagement.dto.UserDto;
import com.k48.leonel.usermanagement.entity.User;
import com.k48.leonel.usermanagement.mapper.UserMapper;
import com.k48.leonel.usermanagement.repository.UserRepository;
import com.k48.leonel.usermanagement.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {


    private UserRepository userRepository;

    @Override
    public UserDto createUser(UserDto userDto) {
        //convert User entity to dto
         User user = UserMapper.mapToUser(userDto);
       User savedUser = userRepository.save(user);

       //convert jpa User  entity into dto
        UserDto saveduserDto = UserMapper.mapUserToDto(savedUser);
            return saveduserDto;
    }

    @Override
    public UserDto getUserById(Long id) {
        Optional<User> optinalUser= userRepository.findById(id);
        User user = optinalUser.get();
         return UserMapper.mapUserToDto(user);
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> users= userRepository.findAll();
        return  users.stream().map(UserMapper::mapUserToDto).collect(Collectors.toList());
    }

    @Override
    public UserDto UpdateUser(UserDto user) {
        User existingUser = userRepository.findById(user.getId()).get();
        existingUser.setEmail(user.getEmail());
        existingUser.setLastname(user.getLastname());
        existingUser.setFirstname(user.getFirstname());

        User UpdateUSer = userRepository.save(existingUser);
        return  UserMapper.mapUserToDto(UpdateUSer);

    }

    @Override
    public void  deleteUser(Long id) {
      userRepository.deleteById(id);
    }


}
