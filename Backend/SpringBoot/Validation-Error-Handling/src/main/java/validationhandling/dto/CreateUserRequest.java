package validationhandling.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import org.springframework.stereotype.Component;

@Getter
public class CreateUserRequest {
    @NotBlank(message = "name cannot be blank.")
    private String name;

    @NotBlank(message = "email cannot be blank.")
    @Email(message = "email must be valid.")
    private String email;

    @Min(value = 18 , message = "age must be >= 18.")
    private Integer age;
}
