package rent.properly.fixitapi.property;

import org.mapstruct.Mapper;
import rent.properly.fixitapi.maintenancerequest.MaintenanceRequestMapper;

@Mapper(componentModel = "spring", uses = MaintenanceRequestMapper.class)
public interface PropertyMapper {
    PropertyDto toDto(Property property);
    Property toEntity(PropertyDto dto);
}
