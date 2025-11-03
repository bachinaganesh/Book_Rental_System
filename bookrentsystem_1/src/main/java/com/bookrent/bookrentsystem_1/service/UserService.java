package com.bookrent.bookrentsystem_1.service;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import com.bookrent.bookrentsystem_1.entities.LoginDto;
import com.bookrent.bookrentsystem_1.entities.UserEntity;
import com.bookrent.bookrentsystem_1.entities.UserEntityDto;
import com.bookrent.bookrentsystem_1.repository.UserRepository;

@Service
public class UserService implements UserDetailsService{

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return this.userRepository.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("User not found"));
    }

    public UserEntityDto registerUser(UserEntity userEntity) {
        UserEntity user = this.userRepository.save(userEntity);

        UserEntityDto userEntityDto = new UserEntityDto(user.getUserId(), user.getFirstName(), user.getLastName(), user.getEmail(), user.getRole());
        return userEntityDto;
    }

    public UserEntityDto loginUser(LoginDto loginDto) throws UsernameNotFoundException{
        UserEntity userEntity = this.userRepository.findByEmail(loginDto.getEmail()).orElseThrow(()-> new UsernameNotFoundException("User not found"));
        if(BCrypt.checkpw(loginDto.getPassword(), userEntity.getPassword())){
            UserEntityDto userEntityDto = new UserEntityDto(userEntity.getUserId(), userEntity.getFirstName(), userEntity.getLastName(), userEntity.getEmail(), userEntity.getRole());
            return userEntityDto;
        }
        return null;
    }

    public boolean isUserExists(Long userId) {
        // check user existed or not
        Optional<UserEntity> user = this.userRepository.findById(userId);
        if(user.isPresent()) {
            return true;
        }
        return false;
    }
}
