package com.pedromolon.movieflix.dto.response;

import lombok.Builder;

@Builder
public record LoginResponse(
        String token
) {
}
