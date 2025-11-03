package com.bookrent.bookrentsystem_1.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookrent.bookrentsystem_1.entities.Book;
import com.bookrent.bookrentsystem_1.entities.ErrorDto;
import com.bookrent.bookrentsystem_1.entities.UserBookRent;
import com.bookrent.bookrentsystem_1.entities.UserBookRentDto;
import com.bookrent.bookrentsystem_1.repository.BookRepository;
import com.bookrent.bookrentsystem_1.repository.RentalRepository;

@Service
public class RentalService {

    @Autowired
    private RentalRepository rentalRepository;
    @Autowired
    private BookRepository bookRepository;

    public Object rentBook(Long userId, Long bookId) {
        List<UserBookRent> userBookRents = this.rentalRepository.findByUserId(userId);
        if(userBookRents.size() >= 2) {
            ErrorDto errorDto = new ErrorDto();
            errorDto.setMessage("User has already reached maximum book rental limit!");
            errorDto.setHttpStatus("BAD_REQUEST");
            errorDto.setLocalDateTime(LocalDateTime.now().toString());
            return errorDto;
        }
        Optional<Book> book = this.bookRepository.findById(bookId);
        if(book.isPresent()) {
            Book book1 = book.get();
            
            UserBookRent userBookRent = new UserBookRent();
            userBookRent.setId(bookId);
            userBookRent.setUserId(userId);
            userBookRent.setRentedAt(LocalDate.now().toString());
            UserBookRent userBookRentSaved = this.rentalRepository.save(userBookRent);

            book1.setAvailabilityStatus("NOT_AVAILABLE");
            this.bookRepository.save(book1);

            UserBookRentDto userBookRentDto = new UserBookRentDto();
            userBookRentDto.setId(userId);
            userBookRentDto.setBook(book1);
            userBookRentDto.setRentedAt(userBookRentSaved.getRentedAt());
            return userBookRentDto;
        }
        return null;
    }

    public List<UserBookRentDto> getActiveRentals(Long userId) {
        List<UserBookRent> userBookRents = this.rentalRepository.findByUserId(userId);
        List<UserBookRentDto> userBookRentDtos = userBookRents.stream().map(userBookRent -> {
            Optional<Book> isBook = this.bookRepository.findById(userBookRent.getId()); 
            UserBookRentDto userBookRentDto = new UserBookRentDto();
            userBookRentDto.setId(userId);
            if(isBook.isPresent()) {
                userBookRentDto.setBook(isBook.get());
            }
            userBookRentDto.setReturnDate(userBookRent.getReturnDate());
            userBookRentDto.setRentedAt(userBookRent.getRentedAt());
            return userBookRentDto;
        }).collect(Collectors.toList());
        return userBookRentDtos;
    }

    public boolean returnBook(Long rentalId) {
        Optional<UserBookRent> bookRent = this.rentalRepository.findById(rentalId);

        if(bookRent.isPresent()) {
            UserBookRent userBookRent = bookRent.get();
            Book book = this.bookRepository.findById(userBookRent.getId()).get();
            book.setAvailabilityStatus("AVAILABLE");
            this.bookRepository.save(book);
            this.rentalRepository.deleteById(rentalId);
            return true;
        }
        return false;
    }
}
