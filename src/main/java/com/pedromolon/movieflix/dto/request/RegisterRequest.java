package com.pedromolon.movieflix.dto.request;

import com.pedromolon.movieflix.model.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotEmpty(message = "Name is required")
        String name,

        @NotEmpty(message = "Email is required")
        @Email(message = "Invalid email")
        String email,

        @NotEmpty(message = "Password is required")
        @Size(min = 6, message = "Password must have at least 6 characters")
        String password,

        Role role
) {
}
