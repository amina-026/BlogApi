package BlogApi.services.impl;

import BlogApi.dtos.comment.CommentCreateDTO;
import BlogApi.dtos.comment.CommentDTO;
import BlogApi.dtos.comment.CommentUpdateDTO;
import BlogApi.models.Comment;
import BlogApi.models.Post;
import BlogApi.payloads.ApiResponse;
import BlogApi.repositories.CommentRepository;
import BlogApi.repositories.PostRepository;
import BlogApi.services.CommentService;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<CommentDTO> getAllComments() {
        return commentRepository.findAll()
                .stream()
                .map(comment -> modelMapper.map(comment, CommentDTO.class))
                .toList();
    }

    @Override
    public CommentDTO getCommentById(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment tapılmadı!"));

        return modelMapper.map(comment, CommentDTO.class);
    }

    @Override
    public ApiResponse createNewComment(CommentCreateDTO createDTO) {
        try {
            Post post = postRepository.findById(createDTO.getPostId())
                    .orElseThrow(() -> new RuntimeException("Post tapılmadı!"));

            Comment comment = modelMapper.map(createDTO, Comment.class);
            comment.setPost(post);

            commentRepository.save(comment);

            return new ApiResponse(true, "Comment uğurla yaradıldı.");

        } catch (Exception e) {
            return new ApiResponse(false, e.getMessage());
        }
    }

    @Override
    public ApiResponse updateComment(Long id, CommentUpdateDTO updateDTO) {
        try {
            Comment comment = commentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Comment tapılmadı!"));

            comment.setContent(updateDTO.getContent());
            comment.setAuthorName(updateDTO.getAuthorName());

            commentRepository.save(comment);

            return new ApiResponse(true, "Comment uğurla yeniləndi.");

        } catch (Exception e) {
            return new ApiResponse(false, e.getMessage());
        }
    }

    @Override
    public ApiResponse deleteComment(Long id) {
        try {
            Comment comment = commentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Comment tapılmadı!"));

            commentRepository.delete(comment);

            return new ApiResponse(true, "Comment uğurla silindi.");

        } catch (Exception e) {
            return new ApiResponse(false, e.getMessage());
        }
    }
}