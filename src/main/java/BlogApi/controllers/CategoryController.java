package BlogApi.controllers;

import BlogApi.dtos.category.CategoryCreateDTO;
import BlogApi.dtos.category.CategoryUpdateDTO;
import BlogApi.payloads.ApiResponse;
import BlogApi.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    @GetMapping
    public List<?> getAll() {
        return service.getAllCategories();
    }

    @PostMapping
    public ApiResponse create(@Valid @RequestBody CategoryCreateDTO request) {
        return service.createNewCategory(request);
    }

    @GetMapping("/{id}")
    public Object getById(@PathVariable Long id) {
        return service.getUpdatedCategory(id);
    }

    @PutMapping("/{id}")
    public ApiResponse update(
            @PathVariable Long id,
            @Valid @RequestBody CategoryUpdateDTO request) {

        return service.updateCategory(id, request);
    }

    @DeleteMapping("/{id}")
    public ApiResponse delete(@PathVariable Long id) {
        return service.deleteCategory(id);
    }
}