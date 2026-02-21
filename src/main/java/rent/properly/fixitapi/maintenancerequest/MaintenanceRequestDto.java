package rent.properly.fixitapi.maintenancerequest;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import rent.properly.fixitapi.OnCreate;
import rent.properly.fixitapi.OnUpdate;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class MaintenanceRequestDto {
    private Long id;

    @NotNull(message = "Property id cannot be blank", groups = {OnCreate.class})
    private Long propertyId;

    @NotBlank(message = "Description cannot be blank", groups = {OnCreate.class})
    @Size(min = 2, message = "Description must be at least 2 characters long", groups = {OnCreate.class, OnUpdate.class})
    private String description;

    @NotNull(message = "Date cannot be null", groups = {OnCreate.class})
    private LocalDateTime dateCreated;

    @NotNull(message = "Status cannot be null", groups = {OnCreate.class})
    private MaintenanceRequestStatus status;

    @NotNull(message = "Priority cannot be null", groups = {OnCreate.class})
    private MaintenanceRequestPriority priority;

    @Min(value = 0, message = "Cost cannot be negative", groups = {OnCreate.class, OnUpdate.class})
    private BigDecimal cost;
}
