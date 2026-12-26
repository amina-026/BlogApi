package BlogApi.exceptions;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends ApiException {

    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(
                resourceName + " tapılmadı: " + fieldName + " = " + fieldValue,
                HttpStatus.NOT_FOUND
        );
    }
}