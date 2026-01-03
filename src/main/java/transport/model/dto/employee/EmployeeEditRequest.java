package transport.model.dto.employee;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class EmployeeEditRequest {
    @NotNull(message = "Employee ID is required.")
    @Positive(message = "Employee ID must be a positive number.")
    private long employeeId;

    @NotNull(message = "Company ID is required.")
    @Positive(message = "Company ID must be a positive number.")
    private long companyId;

    @NotBlank(message = "Employee company name is required.")
    @Size(max = 100, message = "Transport company name cannot be longer than 100 characters.")
    private String name;
}
