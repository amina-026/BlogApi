package BlogApi.payloads;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PageMeta {
    int page;
    int limit;
    long totalItems;
    int totalPages;
}