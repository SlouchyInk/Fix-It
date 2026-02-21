package rent.properly.fixitapi.maintenancerequest;

import com.sun.tools.javac.Main;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import rent.properly.fixitapi.property.Property;
import rent.properly.fixitapi.property.PropertyDto;
import rent.properly.fixitapi.property.PropertyRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class MaintenanceRequestServiceTest {

    @Mock
    private MaintenanceRequestRepository maintenanceRequestRepository;

    @Mock
    private PropertyRepository propertyRepository;

    @Mock
    private MaintenanceRequestMapper maintenanceRequestMapper;

    @Mock
    private MaintenanceRequestService maintenanceRequestService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        maintenanceRequestService = new MaintenanceRequestServiceImpl(maintenanceRequestRepository, propertyRepository, maintenanceRequestMapper);
    }

    @Test
    void createMaintenanceRequest_shouldCallRepositorySave() {
        MaintenanceRequestDto inputDto = new MaintenanceRequestDto();
        Property property = new Property();
        property.setNickname("123 Main Street");
        property.setAddress("Downtown Townhome");
        property.setId(1L);
        inputDto.setStatus(MaintenanceRequestStatus.OPEN);
        inputDto.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        inputDto.setCost(BigDecimal.valueOf(150.0));
        inputDto.setDescription("Test");
        inputDto.setPriority(MaintenanceRequestPriority.MEDIUM);
        inputDto.setPropertyId(property.getId());

        MaintenanceRequest entityToSave = new MaintenanceRequest();
        entityToSave.setStatus(MaintenanceRequestStatus.OPEN);
        entityToSave.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        entityToSave.setCost(BigDecimal.valueOf(150.0));
        entityToSave.setDescription("Test");
        entityToSave.setPriority(MaintenanceRequestPriority.MEDIUM);
        entityToSave.setProperty(property);

        MaintenanceRequest savedEntity = new MaintenanceRequest();
        savedEntity.setId(1L);
        savedEntity.setStatus(MaintenanceRequestStatus.OPEN);
        savedEntity.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        savedEntity.setCost(BigDecimal.valueOf(150.0));
        savedEntity.setDescription("Test");
        savedEntity.setPriority(MaintenanceRequestPriority.MEDIUM);
        savedEntity.setProperty(property);

        MaintenanceRequestDto resultDto = new MaintenanceRequestDto();
        resultDto.setId(1L);
        resultDto.setStatus(MaintenanceRequestStatus.OPEN);
        resultDto.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        resultDto.setCost(BigDecimal.valueOf(150.0));
        resultDto.setDescription("Test");
        resultDto.setPriority(MaintenanceRequestPriority.MEDIUM);
        resultDto.setPropertyId(property.getId());

        when(maintenanceRequestMapper.toEntity(inputDto)).thenReturn(entityToSave);
        when(maintenanceRequestRepository.save(any(MaintenanceRequest.class))).thenReturn(savedEntity);
        when(maintenanceRequestMapper.toDto(savedEntity)).thenReturn(resultDto);
        when(propertyRepository.findById(1L)).thenReturn(Optional.of(property));

        MaintenanceRequestDto result = maintenanceRequestService.createMaintenanceRequest(inputDto);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(MaintenanceRequestStatus.OPEN, result.getStatus());
        assertEquals(LocalDateTime.of(2024, 4, 1, 0, 0, 0), result.getDateCreated());
        assertEquals(BigDecimal.valueOf(150.0), result.getCost());
        assertEquals("Test", result.getDescription());
        assertEquals(MaintenanceRequestPriority.MEDIUM, result.getPriority());
        assertEquals(property.getId(), result.getPropertyId());

        verify(maintenanceRequestRepository, times(1)).save(any(MaintenanceRequest.class));
    }

    @Test
    void getMaintenanceRequestById_whenMaintenanceRequestExists_shouldReturnDto() {
        Property property = new Property();
        property.setNickname("123 Main Street");
        property.setAddress("Downtown Townhome");
        property.setId(1L);

        Long maintenanceRequestId = 1L;

        MaintenanceRequest maintenanceRequestEntity = new MaintenanceRequest();
        maintenanceRequestEntity.setId(maintenanceRequestId);
        maintenanceRequestEntity.setStatus(MaintenanceRequestStatus.OPEN);
        maintenanceRequestEntity.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        maintenanceRequestEntity.setCost(BigDecimal.valueOf(150.0));
        maintenanceRequestEntity.setDescription("Test");
        maintenanceRequestEntity.setPriority(MaintenanceRequestPriority.MEDIUM);
        maintenanceRequestEntity.setProperty(property);

        MaintenanceRequestDto maintenanceRequestDto = new MaintenanceRequestDto();
        maintenanceRequestDto.setId(1L);
        maintenanceRequestDto.setStatus(MaintenanceRequestStatus.OPEN);
        maintenanceRequestDto.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        maintenanceRequestDto.setCost(BigDecimal.valueOf(150.0));
        maintenanceRequestDto.setDescription("Test");
        maintenanceRequestDto.setPriority(MaintenanceRequestPriority.MEDIUM);
        maintenanceRequestDto.setPropertyId(property.getId());


        when(maintenanceRequestRepository.findById(maintenanceRequestId)).thenReturn(Optional.of(maintenanceRequestEntity));
        when(maintenanceRequestMapper.toDto(maintenanceRequestEntity)).thenReturn(maintenanceRequestDto);

        MaintenanceRequestDto result = maintenanceRequestService.getMaintenanceRequestById(maintenanceRequestId);

        assertNotNull(result);
        assertEquals(maintenanceRequestId, result.getId());

        assertEquals(BigDecimal.valueOf(150.0), result.getCost());
        assertEquals("Test", result.getDescription());
        assertEquals(LocalDateTime.of(2024, 4, 1, 0, 0, 0), result.getDateCreated());
        assertEquals(MaintenanceRequestStatus.OPEN, result.getStatus());
        assertEquals(MaintenanceRequestPriority.MEDIUM, result.getPriority());
        assertEquals(property.getId(), result.getPropertyId());
    }

    @Test
    void getMaintenanceRequestById_whenMaintenanceRequestDoesNotExist_shouldThrowException() {
        Long nonExistentId = 999L;
        when(maintenanceRequestRepository.findById(nonExistentId)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> maintenanceRequestService.getMaintenanceRequestById(nonExistentId));

        verify(maintenanceRequestRepository, times(1)).findById(nonExistentId);
    }

    @Test
    void updateMaintenanceRequest_shouldCallRepositorySave() {
        Long maintenanceRequestId = 1L;
        Property property = new Property();
        property.setNickname("123 Main Street");
        property.setAddress("Downtown Townhome");
        property.setId(1L);
        MaintenanceRequest existingMaintenanceRequest = new MaintenanceRequest();
        existingMaintenanceRequest.setId(maintenanceRequestId);
        existingMaintenanceRequest.setStatus(MaintenanceRequestStatus.OPEN);
        existingMaintenanceRequest.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        existingMaintenanceRequest.setCost(BigDecimal.valueOf(150.0));
        existingMaintenanceRequest.setDescription("Test");
        existingMaintenanceRequest.setPriority(MaintenanceRequestPriority.MEDIUM);
        existingMaintenanceRequest.setProperty(property);

        MaintenanceRequestDto updateDto = new MaintenanceRequestDto();
        updateDto.setId(maintenanceRequestId);
        updateDto.setStatus(MaintenanceRequestStatus.CLOSED);
        updateDto.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        updateDto.setCost(BigDecimal.valueOf(150.0));
        updateDto.setDescription("Test");
        updateDto.setPriority(MaintenanceRequestPriority.MEDIUM);
        updateDto.setPropertyId(property.getId());

        MaintenanceRequest updatedEntity = new MaintenanceRequest();
        updatedEntity.setId(maintenanceRequestId);
        updatedEntity.setStatus(MaintenanceRequestStatus.CLOSED);
        updatedEntity.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        updatedEntity.setCost(BigDecimal.valueOf(150.0));
        updatedEntity.setDescription("Test");
        updatedEntity.setPriority(MaintenanceRequestPriority.MEDIUM);
        updatedEntity.setProperty(property);

        MaintenanceRequestDto resultDto = new MaintenanceRequestDto();
        resultDto.setId(maintenanceRequestId);
        resultDto.setStatus(MaintenanceRequestStatus.CLOSED);
        resultDto.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        resultDto.setCost(BigDecimal.valueOf(150.0));
        resultDto.setDescription("Test");
        resultDto.setPriority(MaintenanceRequestPriority.MEDIUM);
        resultDto.setPropertyId(property.getId());

        when(maintenanceRequestRepository.findById(maintenanceRequestId)).thenReturn(Optional.of(existingMaintenanceRequest));
        when(maintenanceRequestRepository.save(any(MaintenanceRequest.class))).thenReturn(updatedEntity);
        when(maintenanceRequestMapper.toDto(updatedEntity)).thenReturn(resultDto);

        MaintenanceRequestDto result = maintenanceRequestService.updateMaintenanceRequest(maintenanceRequestId, updateDto);

        assertEquals(maintenanceRequestId, result.getId());
        assertEquals("Test", result.getDescription());
        assertEquals(LocalDateTime.of(2024, 4, 1, 0, 0, 0), result.getDateCreated());
        assertEquals(MaintenanceRequestStatus.CLOSED, result.getStatus());
        assertEquals(MaintenanceRequestPriority.MEDIUM, result.getPriority());
        assertEquals(property.getId(), result.getPropertyId());

        verify(maintenanceRequestRepository, times(1)).findById(maintenanceRequestId);
        verify(maintenanceRequestRepository, times(1)).save(any(MaintenanceRequest.class));
    }

    @Test
    void deleteMaintenanceRequest_shouldCallDelete() {
        Long maintenanceRequestId = 1L;
        MaintenanceRequest maintenanceRequest = new MaintenanceRequest();
        maintenanceRequest.setId(maintenanceRequestId);

        when(maintenanceRequestRepository.findById(maintenanceRequestId)).thenReturn(Optional.of(maintenanceRequest));

        maintenanceRequestService.deleteMaintenanceRequest(maintenanceRequestId);

        verify(maintenanceRequestRepository, times(1)).findById(maintenanceRequestId);
        verify(maintenanceRequestRepository, times(1)).delete(maintenanceRequest);
    }
}
