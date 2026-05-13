package com.k48.leonel.usermanagement.mapper;

import com.k48.leonel.usermanagement.dto.UserDto;
import com.k48.leonel.usermanagement.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AutoMapperUser  {

    AutoMapperUser MAPPER  = Mappers.getMapper(AutoMapperUser.class);
    UserDto mapToUserDto(User user);
    User mapToUser(UserDto userDto);


}
