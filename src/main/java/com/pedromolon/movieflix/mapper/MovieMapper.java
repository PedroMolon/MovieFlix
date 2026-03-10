package com.pedromolon.movieflix.mapper;

import com.pedromolon.movieflix.dto.request.MovieRequest;
import com.pedromolon.movieflix.dto.response.MovieResponse;
import com.pedromolon.movieflix.model.Category;
import com.pedromolon.movieflix.model.Movie;
import com.pedromolon.movieflix.model.Streaming;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface MovieMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categories", ignore = true)
    @Mapping(target = "streamings", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Movie toEntity(MovieRequest request);

    @Mapping(target = "categoriesName", source = "categories")
    @Mapping(target = "streamingName", source = "streamings")
    MovieResponse toResponse(Movie movie);

    default List<String> mapCategories(List<Category> categories) {
        if (categories == null) return null;
        return categories.stream().map(Category::getName).collect(Collectors.toList());
    }

    default List<String> mapStreamings(List<Streaming> streamings) {
        if (streamings == null) return null;
        return streamings.stream().map(Streaming::getName).collect(Collectors.toList());
    }

}
