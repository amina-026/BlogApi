package BlogApi.services.impl;

import BlogApi.dtos.category.CategoryCreateDTO;
import BlogApi.dtos.category.CategoryDTO;
import BlogApi.dtos.category.CategoryUpdateDTO;
import BlogApi.models.Category;
import BlogApi.payloads.ApiResponse;
import BlogApi.repositories.CategoryRepository;
import BlogApi.services.CategoryService;
import BlogApi.utils.SlugUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<CategoryDTO> getAllCategories() {
        List<Category> categoriesList = categoryRepository.findAll();

        if (!categoriesList.isEmpty()) {
            List<CategoryDTO> categories = categoriesList
                    .stream()
                    .map(category -> modelMapper.map(category, CategoryDTO.class))
                    .toList();

            return categories;
        }

        return List.of();
    }

    @Override
    public ApiResponse createNewCategory(CategoryCreateDTO createDTO) {
        try {
            Category findCategory =
                    categoryRepository.findByNameIgnoreCase(createDTO.getName());

            if (findCategory != null) {
                return new ApiResponse(false, "This category already exists");
            }

            Category category = new Category();
            category.setName(createDTO.getName());
            category.setDescription(createDTO.getDescription());
            category.setSlug(SlugUtil.toSlug(createDTO.getName()));

            categoryRepository.save(category);

            return new ApiResponse(true, "Category created successfully");

        } catch (Exception error) {
            return new ApiResponse(false, error.getMessage());
        }
    }

    @Override
    public CategoryUpdateDTO getUpdatedCategory(Long id) {
        Category findCategory =
                categoryRepository.findById(id).orElseThrow();

        if (findCategory != null) {
            CategoryUpdateDTO category =
                    modelMapper.map(findCategory, CategoryUpdateDTO.class);

            return category;
        }

        return null;
    }

    @Override
    public ApiResponse updateCategory(Long id, CategoryUpdateDTO updateDTO) {
        try {
            Category findCategory =
                    categoryRepository.findById(id).orElseThrow();

            findCategory.setName(updateDTO.getName());
            findCategory.setDescription(updateDTO.getDescription());
            findCategory.setSlug(SlugUtil.toSlug(updateDTO.getName()));

            categoryRepository.save(findCategory);

            return new ApiResponse(true, "Category updated successfully");

        } catch (Exception error) {
            return new ApiResponse(false, error.getMessage());
        }
    }

    @Override
    public ApiResponse deleteCategory(Long id) {
        try {
            categoryRepository.deleteById(id);

            return new ApiResponse(true, "Category deleted successfully");

        } catch (Exception error) {
            return new ApiResponse(false, error.getMessage());
        }
    }
}