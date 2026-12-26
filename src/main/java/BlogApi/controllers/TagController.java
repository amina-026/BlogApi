package BlogApi.controllers;

import BlogApi.dtos.tag.TagCreateDTO;
import BlogApi.dtos.tag.TagDTO;
import BlogApi.dtos.tag.TagUpdateDTO;
import BlogApi.payloads.ApiResponse;
import BlogApi.services.TagService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService service;

    @GetMapping
    public List<TagDTO> getAll() {
        return service.getAllTags();
    }

    @GetMapping("/{id}")
    public TagDTO getById(@PathVariable Long id) {
        return service.getTagById(id);
    }

    @PostMapping
    public ApiResponse create(@Valid @RequestBody TagCreateDTO request) {
        return service.createNewTag(request);
    }

    @PutMapping("/{id}")
    public ApiResponse update(
            @PathVariable Long id,
            @Valid @RequestBody TagUpdateDTO request) {
        return service.updateTag(id, request);
    }

    @DeleteMapping("/{id}")
    public ApiResponse delete(@PathVariable Long id) {
        return service.deleteTag(id);
    }
}