package BlogApi.dtos.comment;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentCreateDTO {

    private String content;
    private String authorName;
    private Long postId;
}