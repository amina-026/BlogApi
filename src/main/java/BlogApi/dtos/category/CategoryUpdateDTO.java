package BlogApi.dtos.category;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryUpdateDTO {

    private String name;
    private String description;

}