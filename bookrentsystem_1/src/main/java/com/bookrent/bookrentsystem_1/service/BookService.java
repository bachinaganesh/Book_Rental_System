package com.bookrent.bookrentsystem_1.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookrent.bookrentsystem_1.entities.Book;
import com.bookrent.bookrentsystem_1.repository.BookRepository;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    public String deleteBook(Long bookId) {
        Optional<Book> book =  this.bookRepository.findById(bookId);
        if(book.isPresent()) {
            this.bookRepository.deleteById(bookId);
            return "DELETED";
        }
        return "NOT_DELETED";
    }

    public Optional<Book> findBookById(Long bookId) {
        return this.bookRepository.findById(bookId);
    }

    public Book updateBook(Book book) {
        return this.bookRepository.save(book);
    }

    public boolean isBookExists(Long bookId) {
        Optional<Book> book = this.findBookById(bookId);
        if(book.isPresent()) {
            return true;
        }
        return false;
    }
}
