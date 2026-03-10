package com.pedromolon.movieflix.mapper;

import com.pedromolon.movieflix.dto.request.StreamingRequest;
import com.pedromolon.movieflix.dto.response.StreamingResponse;
import com.pedromolon.movieflix.model.Streaming;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StreamingMapper {

    @Mapping(target = "id", ignore = true)
    Streaming toEntity(StreamingRequest request);

    StreamingResponse toResponse(Streaming streaming);

}
