package BlogApi.controllers;

import BlogApi.dtos.post.PostCreateDTO;
import BlogApi.dtos.post.PostDTO;
import BlogApi.dtos.post.PostUpdateDTO;
import BlogApi.payloads.ApiResponse;
import BlogApi.services.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService service;

    @GetMapping
    public List<PostDTO> getAll() {
        return service.getAllPosts();
    }

    @GetMapping("/{id}")
    public PostDTO getById(@PathVariable Long id) {
        return service.getPostById(id);
    }

    @PostMapping
    public ApiResponse create(@Valid @RequestBody PostCreateDTO request) {
        return service.createNewPost(request);
    }

    @PutMapping("/{id}")
    public ApiResponse update(
            @PathVariable Long id,
            @Valid @RequestBody PostUpdateDTO request) {
        return service.updatePost(id, request);
    }

    @DeleteMapping("/{id}")
    public ApiResponse delete(@PathVariable Long id) {
        return service.deletePost(id);
    }
}