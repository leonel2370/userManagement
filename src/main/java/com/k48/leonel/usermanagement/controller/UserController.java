package com.k48.leonel.usermanagement.controller;

import com.k48.leonel.usermanagement.dto.UserDto;
import com.k48.leonel.usermanagement.dto.UserDtoRequest;
import com.k48.leonel.usermanagement.mapper.AutoMapperUser;
import com.k48.leonel.usermanagement.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("users")
public class UserController {

    private UserService userService;

    @Operation(
            summary = "Create user",
            description = "Create User is used to save a user in the database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP Status 201 CREATED"
    )
    @PostMapping("create")
    public ResponseEntity<UserDto> CreateUSer(@Valid @RequestBody UserDtoRequest userDtoRequest){
        UserDto saved = userService.createUser(userDtoRequest);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Get User By ID",
            description = "Get a single user from the database using their unique ID"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status 200 OK"
    )
    @GetMapping("{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id){
        UserDto user = userService.getUserById(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @Operation(
            summary = "Get All users",
            description = "Get all users registered in the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status 200 OK"
    )
    @GetMapping("all")
    public ResponseEntity<List<UserDto>> getAlluser(){
        List<UserDto> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @Operation(
            summary = "Update user",
            description = "Update an existing user's information in the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status 200 OK"
    )
    @PutMapping("{id}")
    public ResponseEntity<UserDto> Update(@PathVariable("id") Long userid,
                                          @Valid @RequestBody UserDtoRequest userRequest){
        UserDto userDto = AutoMapperUser.MAPPER.mapRequestToUserDto(userRequest);
        userDto.setId(userid);
        UserDto updatedUser = userService.UpdateUser(userDto);

        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }

    @Operation(
            summary = "Delete user",
            description = "Delete a user from the database using their ID"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status 200 OK"
    )
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return new ResponseEntity<>("User successfully deleted", HttpStatus.OK);
    }
}