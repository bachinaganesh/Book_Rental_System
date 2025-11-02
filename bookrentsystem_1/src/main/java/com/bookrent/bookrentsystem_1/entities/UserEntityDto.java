package com.bookrent.bookrentsystem_1.entities;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserEntityDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String role;
    
}
