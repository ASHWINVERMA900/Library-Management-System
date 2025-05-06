package com.av.libraryManagement.DTOs;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookDTO {
    private String title;
    private String Author;
    private String isbn;
    private Integer quantity;
    private boolean isAvailable;
}
