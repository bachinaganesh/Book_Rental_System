package com.bookrent.bookrentsystem_1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookrent.bookrentsystem_1.entities.LoginDto;
import com.bookrent.bookrentsystem_1.entities.UserEntity;
import com.bookrent.bookrentsystem_1.entities.UserEntityDto;
import com.bookrent.bookrentsystem_1.service.UserService;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    UserService userService;
    @Autowired
    PasswordEncoder passwordEncoder;

    @PostMapping("/signup")
    public ResponseEntity<UserEntityDto> registerUser(@RequestBody UserEntity userEntity) {
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
        if(userEntity.getRole() == null) {
            userEntity.setRole("USER");
        }
        UserEntityDto userEntityDto = this.userService.registerUser(userEntity);
        return new ResponseEntity<>(userEntityDto, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginDto loginDto) {
        UserEntityDto user = this.userService.loginUser(loginDto);
        if(user == null) {
            return new ResponseEntity<>("No user found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(user, HttpStatus.OK);
    }
}
