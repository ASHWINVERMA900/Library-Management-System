package com.av.libraryManagement.controllers;

import com.av.libraryManagement.DTOs.BookDTO;
import com.av.libraryManagement.entities.Book;
import com.av.libraryManagement.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/book")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping("/getAllBooks")
    public ResponseEntity<List<Book>> getAllBooks(){
        return new ResponseEntity<>(bookService.getAllBooks(), HttpStatus.OK);
    }
    @GetMapping("/get-book-by-id/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Optional<Book> optionalBook = Optional.ofNullable(bookService.getById(id)); // Assuming this returns Optional<Book>
        return optionalBook
                .map(ResponseEntity::ok)                 // If present, return 200 OK with the book
                .orElseGet(() -> ResponseEntity.notFound().build()); // If absent, return 404 Not Found
    }

    @PostMapping("/add-book")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Book> addBook(@RequestBody BookDTO book){
        return new ResponseEntity<>(bookService.addBook(book),HttpStatus.OK);
    }
    @PutMapping("/update-book/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Book> updateBook(@RequestBody BookDTO book, @PathVariable Long id){
        return ResponseEntity.ok(bookService.updateBook(book,id));
    }
    @DeleteMapping("/delete-book/{id}")
    public  ResponseEntity<Void> deleteBook(@PathVariable Long id){
     //   return new ResponseEntity<>(bookService.deleteBook(id));
        //one more way
        bookService.deleteBook(id);
        return ResponseEntity.ok().build();
    }
}
