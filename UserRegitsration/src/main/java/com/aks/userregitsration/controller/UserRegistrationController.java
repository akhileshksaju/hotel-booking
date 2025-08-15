package com.aks.userregitsration.controller;


import com.aks.shareddtos.UserDto.UserDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserRegistrationController {

    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser( @Valid @RequestBody UserDto userDto) {

        return new ResponseEntity<>(userDto, HttpStatus.OK);

    }
}
