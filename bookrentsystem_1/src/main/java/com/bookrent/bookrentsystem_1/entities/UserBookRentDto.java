package com.bookrent.bookrentsystem_1.entities;

import lombok.Data;

@Data
public class UserBookRentDto {

    private Long id;
    private Book book;
    private String rentedAt;
    private String returnDate = null;

}
