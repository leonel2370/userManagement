package com.k48.leonel.usermanagement.controller;

import com.k48.leonel.usermanagement.dto.UserDto;
import com.k48.leonel.usermanagement.entity.User;
import com.k48.leonel.usermanagement.exception.ErrorDetails;
import com.k48.leonel.usermanagement.exception.ResourceNotFoundException;
import com.k48.leonel.usermanagement.service.UserService;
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
    @PostMapping("create")
    public ResponseEntity<UserDto> CreateUSer( @Valid @RequestBody UserDto userDto){
        UserDto saved = userService.createUser(userDto);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // build  get User By id Rest APi
    @GetMapping("{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id){
        UserDto user= userService.getUserById(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }


    //Build getAllUser Rest API
    @GetMapping("all")
    public ResponseEntity<List<UserDto>> getAlluser(){
        List<UserDto> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    //Build user Update Rest Api
    @PutMapping("{id}")
    public ResponseEntity<UserDto> Update(@Valid @PathVariable("id") Long userid,
                                          @RequestBody UserDto user){
        user.setId(userid);
        UserDto Updateduser = userService.UpdateUser(user);
        return  new ResponseEntity<>(Updateduser ,HttpStatus.OK) ;
    }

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
