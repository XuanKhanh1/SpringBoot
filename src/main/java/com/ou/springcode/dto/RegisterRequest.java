package com.ou.springcode.dto;

public record RegisterRequest(
    @NotBlank(message = "Username not null")
    @Size(min = 3, max = 50)
    String username,

    @NotBlank(message = "Email not null")
    @Email(message = "Email not correct")
    String email,

    @NotBlank(message = "Password not null")
    @Email(min = 8, message = "Min 8")
    String passwprd
) {
    
}