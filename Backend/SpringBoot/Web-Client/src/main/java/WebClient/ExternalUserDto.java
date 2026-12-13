package WebClient;

public record ExternalUserDto(
        Long id,
        String name,
        String username,
        String email
) {}