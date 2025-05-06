package com.av.libraryManagement.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name= "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookId;
    private String title;
    private String Author;
    private String isbn;
    private Integer quantity;
    private boolean isAvailable;
}
