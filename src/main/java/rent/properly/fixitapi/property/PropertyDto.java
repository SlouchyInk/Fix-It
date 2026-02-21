package rent.properly.fixitapi.property;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import rent.properly.fixitapi.OnCreate;
import rent.properly.fixitapi.OnUpdate;
import rent.properly.fixitapi.maintenancerequest.MaintenanceRequestDto;

import java.util.ArrayList;
import java.util.List;

@Data
public class PropertyDto {
    private Long id;

    @NotBlank(message = "Address cannot be blank", groups = {OnCreate.class})
    @Size(min = 5, message = "Address must be at least 5 characters long", groups = {OnCreate.class, OnUpdate.class})
    private String address;

    private String nickname;
    private List<MaintenanceRequestDto> maintenanceRequests = new ArrayList<>();
}
