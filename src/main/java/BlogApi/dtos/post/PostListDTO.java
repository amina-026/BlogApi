package BlogApi.dtos.post;

import BlogApi.dtos.category.CategoryShortDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostListDTO {

    private Long id;
    private String title;
    private String slug;
    private CategoryShortDTO category;
}