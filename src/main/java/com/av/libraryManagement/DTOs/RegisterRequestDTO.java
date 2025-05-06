package com.av.libraryManagement.DTOs;

import lombok.*;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class RegisterRequestDTO {
    private String username;
    private String email;
    private String password;
}
