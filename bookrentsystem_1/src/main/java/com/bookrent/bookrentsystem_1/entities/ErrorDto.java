package com.bookrent.bookrentsystem_1.entities;

import lombok.Data;

@Data
public class ErrorDto {

    private String message;
    private String httpStatus;
    private String localDateTime;
    
}   
