package BlogApi.dtos.tag;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TagDTO {

    private Long id;
    private String name;
    private String slug;
}