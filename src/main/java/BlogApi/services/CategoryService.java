package BlogApi.services;

import BlogApi.dtos.category.CategoryCreateDTO;
import BlogApi.dtos.category.CategoryDTO;
import BlogApi.dtos.category.CategoryUpdateDTO;
import BlogApi.payloads.ApiResponse;

import java.util.List;

public interface CategoryService {

    List<CategoryDTO> getAllCategories();

    ApiResponse createNewCategory(CategoryCreateDTO createDTO);

    CategoryUpdateDTO getUpdatedCategory(Long id);

    ApiResponse updateCategory(Long id, CategoryUpdateDTO updateDTO);

    ApiResponse deleteCategory(Long id);
}