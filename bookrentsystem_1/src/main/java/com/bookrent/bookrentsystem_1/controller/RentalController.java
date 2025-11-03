package com.bookrent.bookrentsystem_1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookrent.bookrentsystem_1.entities.ErrorDto;
import com.bookrent.bookrentsystem_1.entities.UserBookRentDto;
import com.bookrent.bookrentsystem_1.service.BookService;
import com.bookrent.bookrentsystem_1.service.RentalService;
import com.bookrent.bookrentsystem_1.service.UserService;

@RestController
@RequestMapping("/rentals")
public class RentalController {

    @Autowired
    private RentalService rentalService;
    @Autowired
    private UserService userService;
    @Autowired
    private BookService bookService;


    @PostMapping("/users/{userId}/books/{bookId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> rentBook(@PathVariable Long userId, @PathVariable Long bookId) {
        boolean isUserFound = this.userService.isUserExists(userId);
        if(isUserFound) {
            boolean isBookFound = this.bookService.isBookExists(bookId);
            if(isBookFound) {
                Object result = this.rentalService.rentBook(userId, bookId);
                if(result instanceof ErrorDto)
                    return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
                return new ResponseEntity<>(result, HttpStatus.CREATED);
            }
        }
        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }

    @GetMapping("/active-rentals/users/{userId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<UserBookRentDto>> getActiveRentals(@PathVariable Long userId) {
        List<UserBookRentDto> userBookRentDtos = this.rentalService.getActiveRentals(userId);
        return new ResponseEntity<>(userBookRentDtos, HttpStatus.OK);
    }

    @PutMapping("/{rentalId}")
    public ResponseEntity<Void> returnBook(@PathVariable Long rentalId) {
        boolean isReturned = this.rentalService.returnBook(rentalId);
        if(isReturned) {
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
