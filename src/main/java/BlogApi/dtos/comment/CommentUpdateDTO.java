package BlogApi.dtos.comment;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentUpdateDTO {

    private String content;
    private String authorName;
}