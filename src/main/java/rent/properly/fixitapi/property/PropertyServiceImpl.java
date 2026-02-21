package rent.properly.fixitapi.property;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import rent.properly.fixitapi.Response;
import rent.properly.fixitapi.exception.ResourceNotFoundException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PropertyServiceImpl implements PropertyService {
    private final PropertyMapper propertyMapper;

    private final PropertyRepository propertyRepository;

    public PropertyServiceImpl(PropertyMapper propertyMapper, PropertyRepository propertyRepository) {
        this.propertyMapper = propertyMapper;
        this.propertyRepository = propertyRepository;
    }

    @Override
    public PropertyDto createProperty(PropertyDto propertyDto) {
        Property property = propertyRepository.save(propertyMapper.toEntity(propertyDto));
        return propertyMapper.toDto(property);
    }

    @Override
    public Response<PropertyDto> getAllProperties(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<Property> properties = propertyRepository.findAll(pageable);

        List<Property> propertyList = properties.getContent();
        List<PropertyDto> content = propertyList
                .stream()
                .map(property -> propertyMapper.toDto(property))
                .collect(Collectors.toList());

        Response<PropertyDto> propertyResponse = new Response<>();
        propertyResponse.setContent(content);
        propertyResponse.setPageNo(properties.getNumber());
        propertyResponse.setPageSize(properties.getSize());
        propertyResponse.setTotalElements(properties.getTotalElements());
        propertyResponse.setTotalPages(properties.getTotalPages());
        propertyResponse.setLast(properties.isLast());

        return propertyResponse;
    }

    @Override
    public PropertyDto getPropertyById(Long id) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property", id));
        return propertyMapper.toDto(property);
    }

    @Override
    public PropertyDto updateProperty(Long id, PropertyDto updatedProperty) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property", id));
        property.setAddress(updatedProperty.getAddress());
        property.setNickname(updatedProperty.getNickname());

        Property updatedPropertyEntity = propertyRepository.save(property);
        return propertyMapper.toDto(updatedPropertyEntity);
    }

    @Override
    public void deleteProperty(Long id) {
        Property property = propertyRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Property", id));
        propertyRepository.delete(property);

    }
}
