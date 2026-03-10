package com.pedromolon.movieflix.dto.request;

import jakarta.validation.constraints.NotEmpty;

public record StreamingRequest(
        @NotEmpty(message = "Name is required")
        String name
) {
}
