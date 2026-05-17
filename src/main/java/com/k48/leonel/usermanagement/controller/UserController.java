package com.k48.leonel.usermanagement.controller;

import com.k48.leonel.usermanagement.dto.UserDto;
import com.k48.leonel.usermanagement.entity.User;
import com.k48.leonel.usermanagement.exception.ErrorDetails;
import com.k48.leonel.usermanagement.exception.ResourceNotFoundException;
import com.k48.leonel.usermanagement.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("users")
public class UserController {

    private UserService userService;

    // build create user RestAPI
    @Operation(
            summary = "create user",
            description = "create User is used to saved in database"
    )
    @ApiResponse(
            responseCode ="201",
            description = "HTTP Status 201 CREATED"
    )
    @PostMapping("create")
    public ResponseEntity<UserDto> CreateUSer( @Valid @RequestBody UserDto userDto){
        UserDto saved = userService.createUser(userDto);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Get User By ID",
            description = "Get User By ID is used to saved in database"
    )
    @ApiResponse(
            responseCode ="201",
            description = "HTTP Status 201 CREATED"
    )
    // build  get User By id Rest APi
    @GetMapping("{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id){
        UserDto user= userService.getUserById(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @Operation(
            summary = "Get All user",
            description = "Get All User in database"
    )
    @ApiResponse(
            responseCode ="201",
            description = "HTTP Status 201 CREATED"
    )

    //Build getAllUser Rest API
    @GetMapping("all")
    public ResponseEntity<List<UserDto>> getAlluser(){
        List<UserDto> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @Operation(
            summary = "Update user",
            description = "Update User is use to u in database"
    )
    @ApiResponse(
            responseCode ="201",
            description = "HTTP Status 201 CREATED"
    )
    //Build user Update Rest Api
    @PutMapping("{id}")
    public ResponseEntity<UserDto> Update(@Valid @PathVariable("id") Long userid,
                                          @RequestBody UserDto user){
        user.setId(userid);
        UserDto Updateduser = userService.UpdateUser(user);
        return  new ResponseEntity<>(Updateduser ,HttpStatus.OK) ;
    }

    @Operation(
            summary = "delete user",
            description = "delete User is used to delete user in database"
    )
    @ApiResponse(
            responseCode ="201",
            description = "HTTP Status 201 CREATED"
    )
    //build user delete method RestApi
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteUser( @PathVariable Long id){
        userService.deleteUser(id);
        return  new ResponseEntity<>(" user  successfully deleted",HttpStatus.OK);
    }
//
//    @ExceptionHandler(ResourceNotFoundException.class)
//    public ResponseEntity<ErrorDetails> handleresourceFoundException(ResourceNotFoundException exception, WebRequest webRequest){
//        ErrorDetails errorDetails = new ErrorDetails(
//                LocalDateTime.now(),
//                exception.getMessage(),
//                webRequest.getDescription(false),"USER_NOT_FOUND"
//        );
//        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
//    }


}
