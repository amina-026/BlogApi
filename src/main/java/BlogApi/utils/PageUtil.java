package BlogApi.utils;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public class PageUtil {

    public static Pageable getPageable(int page, int size) {

        if (page < 0) {
            page = 0;
        }

        if (size <= 0) {
            size = 10;
        }

        return PageRequest.of(page, size);
    }

    public static Pageable getPageable(int page, int size, String sortBy) {

        if (page < 0) {
            page = 0;
        }

        if (size <= 0) {
            size = 10;
        }

        return PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.DESC, sortBy)
        );
    }

    public static int getTotalPages(Page<?> data) {
        return data.getTotalPages();
    }

    public static long getTotalElements(Page<?> data) {
        return data.getTotalElements();
    }
}