package transport.model.dto.employee;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import transport.model.enums.EmployeeRole;
import java.math.BigDecimal;

@NoArgsConstructor
@Getter
@Setter
public class EmployeeCreateRequest {
    @NotNull(message = "Company ID is required.")
    @Positive(message = "Company ID must be a positive number.")
    private long companyId;

    @NotBlank(message = "Name is required.")
    @Size(max = 100, message = "Name must not exceed 100 characters.")
    private String name;

    @NotNull(message = "Role is required.")
    private EmployeeRole role;

    @NotNull(message = "Salary is required.")
    @PositiveOrZero(message = "Salary cannot be negative.")
    private BigDecimal salary;


}
