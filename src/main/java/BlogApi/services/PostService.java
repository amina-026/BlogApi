package BlogApi.services;

import BlogApi.dtos.post.PostCreateDTO;
import BlogApi.dtos.post.PostDTO;
import BlogApi.dtos.post.PostUpdateDTO;
import BlogApi.payloads.ApiResponse;

import java.util.List;

public interface PostService {

    List<PostDTO> getAllPosts();

    PostDTO getPostById(Long id);

    ApiResponse createNewPost(PostCreateDTO createDTO);

    ApiResponse updatePost(Long id, PostUpdateDTO updateDTO);

    ApiResponse deletePost(Long id);
}