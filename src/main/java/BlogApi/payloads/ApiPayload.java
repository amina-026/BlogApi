package BlogApi.payloads;

public class ApiPayload<T> {

    private T data;
    private String message;

    public ApiPayload(T data, String message) {
        this.data = data;
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public String getMessage() {
        return message;
    }
}