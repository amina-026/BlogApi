package BlogApi.services.impl;

import BlogApi.dtos.tag.TagCreateDTO;
import BlogApi.dtos.tag.TagDTO;
import BlogApi.dtos.tag.TagUpdateDTO;
import BlogApi.models.Tag;
import BlogApi.payloads.ApiResponse;
import BlogApi.repositories.TagRepository;
import BlogApi.services.TagService;
import BlogApi.utils.SlugUtil;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {

    private final TagRepository tagRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<TagDTO> getAllTags() {
        return tagRepository.findAll()
                .stream()
                .map(tag -> modelMapper.map(tag, TagDTO.class))
                .toList();
    }

    @Override
    public TagDTO getTagById(Long id) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tag tapılmadı!"));

        return modelMapper.map(tag, TagDTO.class);
    }

    @Override
    public ApiResponse createNewTag(TagCreateDTO createDTO) {
        try {
            Tag tag = modelMapper.map(createDTO, Tag.class);

            tag.setSlug(SlugUtil.toSlug(createDTO.getName()));

            tagRepository.save(tag);

            return new ApiResponse(true, "Tag uğurla yaradıldı.");

        } catch (Exception e) {
            return new ApiResponse(false, e.getMessage());
        }
    }

    @Override
    public ApiResponse updateTag(Long id, TagUpdateDTO updateDTO) {
        try {
            Tag tag = tagRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Tag tapılmadı!"));

            tag.setName(updateDTO.getName());
            tag.setSlug(SlugUtil.toSlug(updateDTO.getName()));

            tagRepository.save(tag);

            return new ApiResponse(true, "Tag uğurla yeniləndi.");

        } catch (Exception e) {
            return new ApiResponse(false, e.getMessage());
        }
    }

    @Override
    public ApiResponse deleteTag(Long id) {
        try {
            Tag tag = tagRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Tag tapılmadı!"));

            tagRepository.delete(tag);

            return new ApiResponse(true, "Tag uğurla silindi.");

        } catch (Exception e) {
            return new ApiResponse(false, e.getMessage());
        }
    }
}