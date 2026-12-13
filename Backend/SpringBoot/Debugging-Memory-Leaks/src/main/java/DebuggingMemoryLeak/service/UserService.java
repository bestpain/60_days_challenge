package DebuggingMemoryLeak.service;

import DebuggingMemoryLeak.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    List<User> users = new ArrayList<>();
    public void addUsers(){
        for(int i=0;i<100000;i++){
            users.add(new User(i, "dummy"+ String.valueOf(i)));
        }
    }

    public void deleteUsers(){
        users.clear();
    }
}
