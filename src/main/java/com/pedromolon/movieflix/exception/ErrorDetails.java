package com.pedromolon.movieflix.exception;

public record ErrorDetails(
        int status,
        String message,
        long timestamp
) {
}
