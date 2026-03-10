package com.pedromolon.movieflix.service;

import com.pedromolon.movieflix.dto.request.CategoryRequest;
import com.pedromolon.movieflix.dto.response.CategoryResponse;
import com.pedromolon.movieflix.exception.ResourceNotFoundException;
import com.pedromolon.movieflix.mapper.CategoryMapper;
import com.pedromolon.movieflix.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @Transactional(readOnly = true)
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CategoryResponse getCategoryById(Long id) {
        return categoryMapper.toResponse(
                categoryRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Category not found"))
        );
    }

    @Transactional
    public CategoryResponse saveCategory(CategoryRequest request) {
        return categoryMapper.toResponse(
                categoryRepository.save(categoryMapper.toEntity(request))
        );
    }

    @Transactional
    public CategoryResponse updateCategory(Long id, CategoryRequest request) {
        return categoryRepository.findById(id)
                .stream()
                .map(category -> {
                    category.setName(request.name());
                    return categoryRepository.save(category);
                })
                .map(categoryMapper::toResponse)
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
    }

    @Transactional
    public void deleteCategory(Long id) {
        if (categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id);
        } else {
            throw new ResourceNotFoundException("Category not found");
        }
    }

}
