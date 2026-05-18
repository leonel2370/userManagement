package com.k48.leonel.usermanagement.service.impl;

import com.k48.leonel.usermanagement.dto.UserDto;
import com.k48.leonel.usermanagement.dto.UserDtoRequest;
import com.k48.leonel.usermanagement.entity.User;
import com.k48.leonel.usermanagement.exception.EmailAlreadyExistException;
import com.k48.leonel.usermanagement.exception.ResourceNotFoundException;
import com.k48.leonel.usermanagement.mapper.AutoMapperUser;
import com.k48.leonel.usermanagement.mapper.UserMapper;
import com.k48.leonel.usermanagement.repository.UserRepository;
import com.k48.leonel.usermanagement.service.UserService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {


    private UserRepository userRepository;
    private ModelMapper modelMapper;

    @Override
    public UserDto createUser(UserDtoRequest userDto) {
        //convert User entity to dto
        //User user = UserMapper.mapToUser(userDto)
//        User user = modelMapper.map(userDto,User.class);

        Optional<User> optinalUser = userRepository.findByEmail(userDto.getEmail());

        if(optinalUser.isPresent()) {
            throw new  EmailAlreadyExistException("Email already Exist for User");
        }
        User user = AutoMapperUser.MAPPER.mapToUser(userDto);

         User savedUser = userRepository.save(user);

       //convert jpa User  entity into dto
//        UserDto saveduserDto = UserMapper.mapUserToDto(savedUser);
//        UserDto saveduserDto =modelMapper.map(savedUser,UserDto.class);

            UserDto saveduserDto = AutoMapperUser.MAPPER.mapToUserDto(savedUser);

            return saveduserDto;
    }

    @Override
    public UserDto getUserById(Long id) {
        User user= userRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("user", "id", id)
        );
//        User user = optinalUser.get();
//         return UserMapper.mapUserToDto(user);
//        return  modelMapper.map(user,UserDto.class);
        return AutoMapperUser.MAPPER.mapToUserDto(user);


    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> users= userRepository.findAll() ;
//        return  users.stream().map((user -> modelMapper.map(user,UserDto.class))).collect(Collectors.toList());
//        return  users.stream().map(UserMapper::mapUserToDto).collect(Collectors.toList());
        return  users.stream().map((user -> AutoMapperUser.MAPPER.mapToUserDto(user) )).collect(Collectors.toList());

    }

    @Override
    public UserDto UpdateUser(UserDto user) {
        User existingUser = userRepository.findById(user.getId()).orElseThrow(
                () -> new ResourceNotFoundException("user", "id", user.getId())
        ) ;
        existingUser.setEmail(user.getEmail());
        existingUser.setLastname(user.getLastname());
        existingUser.setFirstname(user.getFirstname());

        User UpdateUSer = userRepository.save(existingUser);
//        return  UserMapper.mapUserToDto(UpdateUSer);
//        return  modelMapper.map(UpdateUSer,UserDto.class);
        return AutoMapperUser.MAPPER.mapToUserDto(UpdateUSer);


    }

    @Override
    public void  deleteUser(Long userId) {
        User existingUser = userRepository.findById(userId).orElseThrow(
                () -> new ResourceNotFoundException("user", "id", userId)
        ) ;
      userRepository.deleteById(userId);
    }


}
