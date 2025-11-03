package com.bookrent.bookrentsystem_1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookrent.bookrentsystem_1.entities.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long>{

}
