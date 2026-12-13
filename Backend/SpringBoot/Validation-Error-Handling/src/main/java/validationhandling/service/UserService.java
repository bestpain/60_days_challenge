package validationhandling.service;

import org.springframework.stereotype.Service;
import validationhandling.dto.CreateUserRequest;
import validationhandling.dto.UserResponse;

@Service
public class UserService {

    public static int userID = 0;
    public UserResponse addUser(CreateUserRequest request){
        userID++;
        return new UserResponse(userID, request.name, request.email, request.age);
    }
}
