package BlogApi.dtos.post;

import BlogApi.dtos.category.CategoryShortDTO;
import BlogApi.dtos.tag.TagShortDTO;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PostDTO {

    private Long id;
    private String title;
    private String content;
    private String slug;
    private CategoryShortDTO category;
    private List<TagShortDTO> tags;
}