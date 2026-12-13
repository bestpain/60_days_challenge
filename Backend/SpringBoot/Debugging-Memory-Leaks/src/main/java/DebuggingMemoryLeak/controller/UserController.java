package DebuggingMemoryLeak.controller;

import DebuggingMemoryLeak.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/add")
    public ResponseEntity<Void> addUsers(){
        userService.addUsers();
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteUsers(){
        userService.deleteUsers();
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
