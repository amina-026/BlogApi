package BlogApi.dtos.category;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryShortDTO {

    private Long id;
    private String name;
    private String slug;
}