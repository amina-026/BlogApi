package BlogApi.controllers;

import BlogApi.dtos.comment.CommentCreateDTO;
import BlogApi.dtos.comment.CommentDTO;
import BlogApi.dtos.comment.CommentUpdateDTO;
import BlogApi.payloads.ApiResponse;
import BlogApi.services.CommentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/comments")
public class CommentController {

    private final CommentService service;

    public CommentController(CommentService service) {
        this.service = service;
    }

    @GetMapping
    public List<CommentDTO> getAll() {
        return service.getAllComments();
    }

    @GetMapping("/{id}")
    public CommentDTO getById(@PathVariable Long id) {
        return service.getCommentById(id);
    }

    @PostMapping
    public ApiResponse create(@Valid @RequestBody CommentCreateDTO request) {
        return service.createNewComment(request);
    }

    @PutMapping("/{id}")
    public ApiResponse update(
            @PathVariable Long id,
            @Valid @RequestBody CommentUpdateDTO request) {
        return service.updateComment(id, request);
    }

    @DeleteMapping("/{id}")
    public ApiResponse delete(@PathVariable Long id) {
        return service.deleteComment(id);
    }
}