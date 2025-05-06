package com.av.libraryManagement.repositories;

import com.av.libraryManagement.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // The findById method is inherited from JpaRepository and does not need to be
    // redefined.
}
