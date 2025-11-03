package com.bookrent.bookrentsystem_1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookrent.bookrentsystem_1.entities.UserBookRent;

@Repository
public interface RentalRepository extends JpaRepository<UserBookRent, Long>{

    List<UserBookRent> findByUserId(Long userId);
}
