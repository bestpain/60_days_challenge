package generics.q1;

public class ApiResponse<T> {
    private T data;
    private String message;
    private boolean success;

    ApiResponse(String message, boolean status){
        this.message = message;
        success = status;
    }

    ApiResponse(T data){
        this("data fetched.", true);
        this.data = data;
    }

    ApiResponse(String message){
        this(message, false);
    }

    public T getData() {
        return data;
    }

    static <T> ApiResponse<T> success(T data){
        return new ApiResponse<>(data);
    }

    static <T> ApiResponse<T> failure(String message){
        return new ApiResponse<>(message);
    }

    @Override
    public String toString() {
        return "ApiResponse{" +
                "data=" + data +
                ", message='" + message + '\'' +
                ", success=" + success +
                '}';
    }
}
