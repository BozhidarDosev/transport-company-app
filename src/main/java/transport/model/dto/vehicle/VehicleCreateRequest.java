package transport.model.dto.vehicle;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import transport.model.enums.VehicleType;

@NoArgsConstructor
@Getter
@Setter
public class VehicleCreateRequest {
    @NotNull(message = "Vehicle type is required.")
    private VehicleType type;

    @NotBlank(message = "Registration number is required.")
    @Size(max = 8, message = "Registration number cannot be longer than 8 characters.")
    @Size(min = 7, message = "Registration number cannot be less than 7 characters.")
    private String registrationNumber;

    @NotNull(message = "Company ID is required.")
    @Positive(message = "Company ID must be a positive number.")
    private long companyId;

    @NotNull(message = "Capacity is required.")
    @PositiveOrZero(message = "Capacity cannot be negative.")
    private int capacity;
}
