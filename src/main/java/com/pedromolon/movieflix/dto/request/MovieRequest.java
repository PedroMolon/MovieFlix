package com.pedromolon.movieflix.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
import java.util.List;

public record MovieRequest(
        @NotEmpty(message = "Title is required")
        String title,

        @NotEmpty(message = "Description is required")
        String description,

        @NotNull(message = "Release date cannot be null")
        @JsonFormat(pattern = "dd/MM/yyyy")
        LocalDate releaseDate,

        @NotNull(message = "Rating is required")
        @Positive(message = "Rating must be positive")
        Integer rating,

        @NotNull(message = "Categories is required")
        List<Long> categoriesIds,

        @NotNull(message = "Streaming is required")
        List<Long> streamingIds
) {
}
