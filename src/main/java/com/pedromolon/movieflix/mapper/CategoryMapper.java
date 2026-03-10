package com.pedromolon.movieflix.mapper;

import com.pedromolon.movieflix.dto.request.CategoryRequest;
import com.pedromolon.movieflix.dto.response.CategoryResponse;
import com.pedromolon.movieflix.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "id", ignore = true)
    Category toEntity(CategoryRequest request);

    CategoryResponse toResponse(Category category);

}
