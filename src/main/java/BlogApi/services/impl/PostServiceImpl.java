package BlogApi.services.impl;

import BlogApi.dtos.post.PostCreateDTO;
import BlogApi.dtos.post.PostDTO;
import BlogApi.dtos.post.PostUpdateDTO;
import BlogApi.models.Category;
import BlogApi.models.Post;
import BlogApi.models.Tag;
import BlogApi.payloads.ApiResponse;
import BlogApi.repositories.CategoryRepository;
import BlogApi.repositories.PostRepository;
import BlogApi.repositories.TagRepository;
import BlogApi.services.PostService;
import BlogApi.utils.SlugUtil;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<PostDTO> getAllPosts() {
        return postRepository.findAll()
                .stream()
                .map(post -> modelMapper.map(post, PostDTO.class))
                .toList();
    }

    @Override
    public PostDTO getPostById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post tapılmadı!"));

        return modelMapper.map(post, PostDTO.class);
    }

    @Override
    public ApiResponse createNewPost(PostCreateDTO createDTO) {
        try {
            Post post = modelMapper.map(createDTO, Post.class);

            Category category = categoryRepository.findById(createDTO.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category tapılmadı!"));

            post.setCategory(category);
            post.setSlug(SlugUtil.toSlug(createDTO.getTitle()));

            if (createDTO.getTagIds() != null) {
                List<Tag> tags = tagRepository.findAllById(createDTO.getTagIds());
                if (tags.size() != createDTO.getTagIds().stream().distinct().count()) {
                    throw new RuntimeException("Tag-lərdən biri tapılmadı!");
                }
                post.setTags(tags);
            }

            postRepository.save(post);

            return new ApiResponse(true, "Post uğurla yaradıldı.");

        } catch (Exception e) {
            return new ApiResponse(false, e.getMessage());
        }
    }

    @Override
    public ApiResponse updatePost(Long id, PostUpdateDTO updateDTO) {
        try {
            Post post = postRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Post tapılmadı!"));

            post.setTitle(updateDTO.getTitle());
            post.setContent(updateDTO.getContent());
            post.setSlug(SlugUtil.toSlug(updateDTO.getTitle()));

            if (updateDTO.getCategoryId() != null) {
                Category category = categoryRepository.findById(updateDTO.getCategoryId())
                        .orElseThrow(() -> new RuntimeException("Category tapılmadı!"));

                post.setCategory(category);
            }

            if (updateDTO.getTagIds() != null) {
                List<Tag> tags = tagRepository.findAllById(updateDTO.getTagIds());

                if (tags.size() != updateDTO.getTagIds().stream().distinct().count()) {
                    throw new RuntimeException("Tag-lərdən biri tapılmadı!");
                }

                post.setTags(tags);
            }

            postRepository.save(post);

            return new ApiResponse(true, "Post uğurla yeniləndi.");

        } catch (Exception e) {
            return new ApiResponse(false, e.getMessage());
        }
    }

    @Override
    public ApiResponse deletePost(Long id) {
        try {
            Post post = postRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Post tapılmadı!"));

            postRepository.delete(post);

            return new ApiResponse(true, "Post uğurla silindi.");

        } catch (Exception e) {
            return new ApiResponse(false, e.getMessage());
        }
    }
}