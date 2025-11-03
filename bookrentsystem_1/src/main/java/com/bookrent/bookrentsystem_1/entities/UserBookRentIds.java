package com.bookrent.bookrentsystem_1.entities;

import java.io.Serializable;

import lombok.Data;

@Data
public class UserBookRentIds implements Serializable{

    private Long id;
    private Long userId;
}
