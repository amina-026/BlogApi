package BlogApi.services;

import BlogApi.dtos.tag.TagCreateDTO;
import BlogApi.dtos.tag.TagDTO;
import BlogApi.dtos.tag.TagUpdateDTO;
import BlogApi.payloads.ApiResponse;

import java.util.List;

public interface TagService {

    List<TagDTO> getAllTags();

    TagDTO getTagById(Long id);

    ApiResponse createNewTag(TagCreateDTO createDTO);

    ApiResponse updateTag(Long id, TagUpdateDTO updateDTO);

    ApiResponse deleteTag(Long id);
}