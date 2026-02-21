package rent.properly.fixitapi.property;

import rent.properly.fixitapi.Response;

public interface PropertyService {
    PropertyDto createProperty(PropertyDto propertyDto);
    Response<PropertyDto> getAllProperties(int pageNo, int pageSize);
    PropertyDto getPropertyById(Long id);
    PropertyDto updateProperty(Long id, PropertyDto updatedProperty);
    void deleteProperty(Long id);
}
