package transport.model.dto.company;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter

public class CompanyCreateRequest {
    @NotBlank(message = "Transport company name is required.")
    @Size(max = 100, message = "Transport company name cannot be longer than 100 characters.")
    private String name;


}
