package generics.q1;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

record User(int id, String name){};
record Order(int orderId, int userId){};
record UserDTO(int id, String name, int age){
    @Override
    public String toString() {
        return "UserDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
};

public class Demo {
    public static void main(String[] args) {
        ApiResponse<User> userApiResponse = ApiResponse.success(new User(1, "check"));
        ApiResponse<List<User>> listApiResponse = ApiResponse.success(new ArrayList<>(List.of(new User(3,"rock"), new User(4,"john"))));
        ApiResponse<Order> orderApiResponse = ApiResponse.success(new Order(3455, 65));
        Map<String, Object> map = new HashMap<>();
        map.put("Hello", new User(4, "cena"));
        ApiResponse<Map<String, Object>> mapApiResponse = ApiResponse.success(map);


        ApiResponse<UserDTO> userDTOApiResponse = transform(userApiResponse , (User data) -> new UserDTO(data.id(), data.name(), 55));
        System.out.println(userDTOApiResponse);
    }

    public static  <T,R> ApiResponse<R> transform(ApiResponse<T> response, Function<T, R> mapper){
        R newResponse = mapper.apply(response.getData());
        return ApiResponse.success(newResponse);
    }

}
