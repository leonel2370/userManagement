package com.k48.leonel.usermanagement.mapper;

import com.k48.leonel.usermanagement.dto.UserDto;
import com.k48.leonel.usermanagement.entity.User;


public class UserMapper {

    public static UserDto mapUserToDto(User user){
        //convert user to dto
        UserDto userDto = new UserDto(
                user.getId(),
                user.getFirstname(),
                user.getLastname(),
                user.getEmail()
        );
        return  userDto;
    };

    //convert UserDto into use jpa entity
   public  static User mapToUser(UserDto userDto){
        User user = new User(
                userDto.getId(),
                userDto.getFirstname(),
                userDto.getLastname(),
                userDto.getEmail()
        );
        return user;
    }
}
