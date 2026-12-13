package RestClient;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class PostService {

    private final RestClient restClient;

    public PostService(RestClient restClient){
        this.restClient = restClient;
    }

    public List<PostDTO> getPosts(){
        return restClient.get().uri("/userss").retrieve().body(
                new ParameterizedTypeReference<List<PostDTO>>() {
                }
        );
    }
}
