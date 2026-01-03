package transport.model.dto.transport;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@NoArgsConstructor
@Getter
@Setter
public class TransportCreateRequest {
    @NotBlank(message = "Departure address is required.")
    @Size(max = 255, message = "Departure address cannot be longer than 255 characters.")
    private String fromLocation;

    @NotBlank(message = "Arrival address is required.")
    @Size(max = 255, message = "Arrival address cannot be longer than 255 characters.")
    private String toLocation;

    @NotNull(message = "Departure date and time are required.")
    private LocalDate departure;

    @NotNull(message = "Arrival date and time are required.")
    private LocalDate arrival;

    @NotNull(message = "Transport price is required.")
    @PositiveOrZero(message = "Transport price cannot be negative.")
    private double price;

    @NotNull(message = "Payment status is required.")
    private boolean paid;

    @PositiveOrZero(message = "Cargo weight cannot be negative.")
    private Double cargoWeight;

    @NotNull(message = "Vehicle ID is required.")
    @Positive(message = "Vehicle ID must be a positive number.")
    private long vehicleId;

    @NotNull(message = "Driver ID is required.")
    @Positive(message = "Driver ID must be a positive number.")
    private long driverId;

    @NotNull(message = "Company ID is required.")
    @Positive(message = "Company ID must be a positive number.")
    private long companyId;
}
