package rent.properly.fixitapi.maintenancerequest;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.bytebuddy.asm.Advice;
import rent.properly.fixitapi.property.Property;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MaintenanceRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "property_id")
    private Property property;

    @NotBlank
    private String description;

    @NotNull
    private LocalDateTime dateCreated;

    private LocalDateTime dateUpdated;

    @NotNull
    @Enumerated(EnumType.STRING)
    private MaintenanceRequestStatus status;

    @NotNull
    @Enumerated(EnumType.STRING)
    private MaintenanceRequestPriority priority;

    private BigDecimal cost;

}
