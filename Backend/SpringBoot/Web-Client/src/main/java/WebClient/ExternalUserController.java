package WebClient;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.concurrent.FutureTask;

@RestController
@RequestMapping("/apis")
public class ExternalUserController {

    private final ExternalUserService externalUserService;

    public ExternalUserController(ExternalUserService externalUserService) {
        this.externalUserService = externalUserService;
    }

    @GetMapping("/users/{id}")
    public Mono<ExternalUserDto> getUserByID(@PathVariable Long id) {
        Mono<ExternalUserDto> result = externalUserService.getUser(id);
        System.out.println("Should run before" + result);
        return result;
    }
}
