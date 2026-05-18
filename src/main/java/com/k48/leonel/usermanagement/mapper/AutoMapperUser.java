package com.k48.leonel.usermanagement.mapper;

import com.k48.leonel.usermanagement.dto.UserDto;
import com.k48.leonel.usermanagement.dto.UserDtoRequest;
import com.k48.leonel.usermanagement.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AutoMapperUser {

    AutoMapperUser MAPPER = Mappers.getMapper(AutoMapperUser.class);
    UserDto mapToUserDto(User user);
    @Mapping(target = "id", ignore = true)
    User mapToUser(UserDtoRequest userDtoRequest);
    @Mapping(target = "id", ignore = true)
    UserDto mapRequestToUserDto(UserDtoRequest userDtoRequest);
}
