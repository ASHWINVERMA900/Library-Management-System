package com.av.libraryManagement.services;

import com.av.libraryManagement.DTOs.BookDTO;
import com.av.libraryManagement.entities.Book;
import com.av.libraryManagement.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getById(Long id) {
       return  bookRepository.findById(id).orElseThrow(()->new RuntimeException("Book not found with given id"));
    }
    public  Book addBook(BookDTO bookDTO){
        Book book = new Book();
        book.setAuthor(bookDTO.getAuthor());
        book.setTitle(bookDTO.getTitle());
        book.setQuantity(bookDTO.getQuantity());
        book.setIsbn(bookDTO.getIsbn());
        book.setAvailable(bookDTO.isAvailable());
        return bookRepository.save(book);
    }
    public Book updateBook(BookDTO bookDTO,Long id){
Book existingbook =  bookRepository.findById(id).orElseThrow(()->new RuntimeException("Not found"));
        existingbook.setAuthor(bookDTO.getAuthor());
        existingbook.setTitle(bookDTO.getTitle());
        existingbook.setQuantity(bookDTO.getQuantity());
        existingbook.setIsbn(bookDTO.getIsbn());
        existingbook.setAvailable(bookDTO.isAvailable());
        return bookRepository.save(existingbook);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}
