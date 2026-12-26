package BlogApi.services;

import BlogApi.dtos.comment.CommentCreateDTO;
import BlogApi.dtos.comment.CommentDTO;
import BlogApi.dtos.comment.CommentUpdateDTO;
import BlogApi.payloads.ApiResponse;

import java.util.List;

public interface CommentService {

    List<CommentDTO> getAllComments();

    CommentDTO getCommentById(Long id);

    ApiResponse createNewComment(CommentCreateDTO createDTO);

    ApiResponse updateComment(Long id, CommentUpdateDTO updateDTO);

    ApiResponse deleteComment(Long id);
}