package rent.properly.fixitapi.property;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class PropertyServiceTest {

    @Mock
    private PropertyRepository propertyRepository;

    @Mock
    private PropertyMapper propertyMapper;

    private PropertyService propertyService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        propertyService = new PropertyServiceImpl(propertyMapper, propertyRepository);
    }

    @Test
    void createProperty_shouldCallRepositorySave() {
        PropertyDto inputDto = new PropertyDto();
        inputDto.setAddress("123 Main Street");
        inputDto.setNickname("Downtown Townhome");

        Property entityToSave = new Property();
        entityToSave.setAddress("123 Main Street");
        entityToSave.setNickname("Downtown Townhome");

        Property savedEntity = new Property();
        savedEntity.setId(1L);
        savedEntity.setAddress("123 Main Street");
        savedEntity.setNickname("Downtown Townhome");

        PropertyDto resultDto = new PropertyDto();
        resultDto.setId(1L);
        resultDto.setAddress("123 Main Street");
        resultDto.setNickname("Downtown Townhome");

        when(propertyMapper.toEntity(inputDto)).thenReturn(entityToSave);
        when(propertyRepository.save(any(Property.class))).thenReturn(savedEntity);
        when(propertyMapper.toDto(savedEntity)).thenReturn(resultDto);

        PropertyDto result = propertyService.createProperty(inputDto);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("123 Main Street", result.getAddress());
        assertEquals("Downtown Townhome", result.getNickname());

        verify(propertyRepository, times(1)).save(any(Property.class));
    }

    @Test
    void getPropertyById_whenPropertyExists_shouldReturnDto() {
        Long propertyId = 1L;

        Property propertyEntity = new Property();
        propertyEntity.setId(propertyId);
        propertyEntity.setAddress("123 Main Street");
        propertyEntity.setNickname("Downtown Townhome");

        PropertyDto propertyDto = new PropertyDto();
        propertyDto.setId(propertyId);
        propertyDto.setAddress("123 Main Street");
        propertyDto.setNickname("Downtown Townhome");

        when(propertyRepository.findById(propertyId)).thenReturn(Optional.of(propertyEntity));
        when(propertyMapper.toDto(propertyEntity)).thenReturn(propertyDto);

        PropertyDto result = propertyService.getPropertyById(propertyId);

        assertNotNull(result);
        assertEquals(propertyId, result.getId());
        assertEquals("123 Main Street", result.getAddress());
        assertEquals("Downtown Townhome", result.getNickname());

        verify(propertyRepository, times(1)).findById(propertyId);
    }

    @Test
    void getPropertyById_whenPropertyDoesNotExist_shouldThrowException() {
        Long nonExistentId = 999L;
        when(propertyRepository.findById(nonExistentId)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> propertyService.getPropertyById(nonExistentId));

        verify(propertyRepository, times(1)).findById(nonExistentId);
    }

    @Test
    void updateProperty_shouldCallRepositorySave() {
        Long propertyId = 1L;
        Property existingProperty = new Property();
        existingProperty.setId(propertyId);
        existingProperty.setAddress("Old Address");
        existingProperty.setNickname("Old Nickname");

        PropertyDto updateDto = new  PropertyDto();
        updateDto.setId(propertyId);
        updateDto.setAddress("New Address");
        updateDto.setNickname("New Nickname");

        Property updatedEntity = new Property();
        updatedEntity.setId(propertyId);
        updatedEntity.setAddress("New Address");
        updatedEntity.setNickname("New Nickname");

        PropertyDto resultDto = new PropertyDto();
        resultDto.setId(propertyId);
        resultDto.setAddress("New Address");
        resultDto.setNickname("New Nickname");

        when(propertyRepository.findById(propertyId)).thenReturn(Optional.of(existingProperty));
        when(propertyRepository.save(any(Property.class))).thenReturn(updatedEntity);
        when(propertyMapper.toDto(updatedEntity)).thenReturn(resultDto);

        PropertyDto result = propertyService.updateProperty(propertyId, updateDto);

        assertEquals(propertyId, result.getId());
        assertEquals("New Address", result.getAddress());
        assertEquals("New Nickname", result.getNickname());

        verify(propertyRepository, times(1)).findById(propertyId);
        verify(propertyRepository, times(1)).save(any(Property.class));
    }

    @Test
    void deleteProperty_shouldCallDelete() {
        Long propertyId = 1L;
        Property property = new Property();
        property.setId(propertyId);

        when(propertyRepository.findById(propertyId)).thenReturn(Optional.of(property));

        propertyService.deleteProperty(propertyId);

        verify(propertyRepository, times(1)).findById(propertyId);
        verify(propertyRepository, times(1)).delete(property);
    }
}
