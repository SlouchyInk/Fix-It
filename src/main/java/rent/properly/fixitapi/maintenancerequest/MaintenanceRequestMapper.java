package rent.properly.fixitapi.maintenancerequest;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MaintenanceRequestMapper {
    @Mapping(source = "property.id", target = "propertyId")
    MaintenanceRequestDto toDto(MaintenanceRequest maintenanceRequest);

    @Mapping(source = "propertyId", target = "property.id")
    MaintenanceRequest toEntity(MaintenanceRequestDto dto);
}
