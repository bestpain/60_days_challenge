package WebClient;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class ExternalUserService {
    private final WebClient jsonPlaceholderClient;

    public ExternalUserService(
            WebClient jsonPlaceholderClient) {
        this.jsonPlaceholderClient = jsonPlaceholderClient;
    }

    public Mono<ExternalUserDto> getUser(Long id) {
        return jsonPlaceholderClient.get().uri("/users/{id}", id)
                .retrieve().bodyToMono(ExternalUserDto.class);
    }



}
