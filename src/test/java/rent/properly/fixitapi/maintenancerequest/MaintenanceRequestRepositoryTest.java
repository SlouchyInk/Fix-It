package rent.properly.fixitapi.maintenancerequest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import rent.properly.fixitapi.property.Property;
import rent.properly.fixitapi.property.PropertyRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class MaintenanceRequestRepositoryTest {

    @Autowired
    private MaintenanceRequestRepository maintenanceRequestRepository;

    @Autowired
    private PropertyRepository propertyRepository;

    @Test
    void saveMaintenanceRequest_shouldPersistToDatabase() {
        MaintenanceRequest maintenanceRequest = new MaintenanceRequest();
        Property property = new Property();
        property.setAddress("123 Main St");
        property.setNickname("Test Property");
        Property savedProperty = propertyRepository.save(property);
        maintenanceRequest.setCost(BigDecimal.valueOf(150.0));
        maintenanceRequest.setDescription("test");
        maintenanceRequest.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        maintenanceRequest.setStatus(MaintenanceRequestStatus.OPEN);
        maintenanceRequest.setPriority(MaintenanceRequestPriority.HIGH);
        maintenanceRequest.setProperty(savedProperty);

        MaintenanceRequest saved = maintenanceRequestRepository.save(maintenanceRequest);

        assertNotNull(saved.getId());
        assertEquals(BigDecimal.valueOf(150.0), saved.getCost());
        assertEquals("test", saved.getDescription());
        assertEquals(LocalDateTime.of(2024, 4, 1, 0, 0, 0), saved.getDateCreated());
        assertEquals(MaintenanceRequestStatus.OPEN, saved.getStatus());
        assertEquals(MaintenanceRequestPriority.HIGH, saved.getPriority());
        assertEquals(savedProperty.getId(), saved.getProperty().getId());
    }

    @Test
    void findById_whenMaintenanceRequestExist_shouldReturnMaintenanceRequest() {
        MaintenanceRequest maintenanceRequest = new MaintenanceRequest();
        Property property = new Property();
        property.setAddress("123 Main St");
        property.setNickname("Test Property");
        Property savedProperty = propertyRepository.save(property);
        maintenanceRequest.setCost(BigDecimal.valueOf(150.0));
        maintenanceRequest.setDescription("test");
        maintenanceRequest.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        maintenanceRequest.setStatus(MaintenanceRequestStatus.OPEN);
        maintenanceRequest.setPriority(MaintenanceRequestPriority.HIGH);
        maintenanceRequest.setProperty(savedProperty);

        MaintenanceRequest saved = maintenanceRequestRepository.save(maintenanceRequest);

        Optional<MaintenanceRequest> found = maintenanceRequestRepository.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals(saved.getId(), found.get().getId());
        assertEquals(BigDecimal.valueOf(150.0), saved.getCost());
        assertEquals("test", saved.getDescription());
        assertEquals(LocalDateTime.of(2024, 4, 1, 0, 0, 0), saved.getDateCreated());
        assertEquals(MaintenanceRequestStatus.OPEN, saved.getStatus());
        assertEquals(MaintenanceRequestPriority.HIGH, saved.getPriority());
        assertEquals(savedProperty.getId(), saved.getProperty().getId());
    }

    @Test
    void findById_whenMaintenanceRequestDoesNotExist_shouldReturnEmpty() {
        Optional<MaintenanceRequest> found = maintenanceRequestRepository.findById(12345L);
        assertFalse(found.isPresent());
    }

    @Test
    void findAll_shouldReturnAllMaintenanceRequests() {
        MaintenanceRequest maintenanceRequest1 = new MaintenanceRequest();
        Property property1 = new Property();
        property1.setAddress("123 Main St");
        property1.setNickname("Test Property");
        Property savedProperty1 = propertyRepository.save(property1);
        maintenanceRequest1.setCost(BigDecimal.valueOf(150.0));
        maintenanceRequest1.setDescription("test");
        maintenanceRequest1.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        maintenanceRequest1.setStatus(MaintenanceRequestStatus.OPEN);
        maintenanceRequest1.setPriority(MaintenanceRequestPriority.HIGH);
        maintenanceRequest1.setProperty(savedProperty1);
        maintenanceRequestRepository.save(maintenanceRequest1);

        MaintenanceRequest maintenanceRequest2 = new MaintenanceRequest();
        Property property2 = new Property();
        property2.setAddress("123 Main Ave");
        property2.setNickname("Test Property2");
        Property savedProperty2 = propertyRepository.save(property2);
        maintenanceRequest2.setCost(BigDecimal.valueOf(150.0));
        maintenanceRequest2.setDescription("test");
        maintenanceRequest2.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        maintenanceRequest2.setStatus(MaintenanceRequestStatus.OPEN);
        maintenanceRequest2.setPriority(MaintenanceRequestPriority.HIGH);
        maintenanceRequest2.setProperty(savedProperty2);
        maintenanceRequestRepository.save(maintenanceRequest2);

        assertEquals(2, maintenanceRequestRepository.findAll().size());
    }

    @Test
    void deleteById_shouldDeleteMaintenanceRequest() {
        MaintenanceRequest maintenanceRequest = new MaintenanceRequest();
        Property property = new Property();
        property.setAddress("123 Main St");
        property.setNickname("Test Property");
        Property savedProperty = propertyRepository.save(property);
        maintenanceRequest.setCost(BigDecimal.valueOf(150.0));
        maintenanceRequest.setDescription("test");
        maintenanceRequest.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        maintenanceRequest.setStatus(MaintenanceRequestStatus.OPEN);
        maintenanceRequest.setPriority(MaintenanceRequestPriority.HIGH);
        maintenanceRequest.setProperty(savedProperty);

        MaintenanceRequest saved = maintenanceRequestRepository.save(maintenanceRequest);

        maintenanceRequestRepository.deleteById(saved.getId());
        assertEquals(0, maintenanceRequestRepository.findAll().size());
    }

    @Test
    void updateMaintenanceRequest_shouldPersistChange() {
        MaintenanceRequest maintenanceRequest = new MaintenanceRequest();
        Property property = new Property();
        property.setAddress("Original Property Address");
        property.setNickname("Original Property Nickname");
        Property savedProperty = propertyRepository.save(property);
        maintenanceRequest.setCost(BigDecimal.valueOf(150.0));
        maintenanceRequest.setDescription("Original Description");
        maintenanceRequest.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        maintenanceRequest.setStatus(MaintenanceRequestStatus.OPEN);
        maintenanceRequest.setPriority(MaintenanceRequestPriority.HIGH);
        maintenanceRequest.setProperty(savedProperty);

        MaintenanceRequest saved = maintenanceRequestRepository.save(maintenanceRequest);

        Property updatedProperty = new Property();
        updatedProperty.setNickname("Updated Property Nickname");
        updatedProperty.setAddress("Updated Property Address");
        saved.setProperty(updatedProperty);
        saved.setCost((BigDecimal.valueOf(16.0)));
        saved.setDescription("Updated Description");
        saved.setDateCreated(LocalDateTime.of(2025, 4, 1, 0, 0, 0));
        saved.setPriority(MaintenanceRequestPriority.URGENT);
        saved.setStatus(MaintenanceRequestStatus.IN_PROGRESS);
        propertyRepository.save(updatedProperty);
        maintenanceRequestRepository.save(saved);

        MaintenanceRequest updated = maintenanceRequestRepository.findById(saved.getId()).get();

        assertEquals(BigDecimal.valueOf(16.0), updated.getCost());
        assertEquals("Updated Description", updated.getDescription());
        assertEquals(LocalDateTime.of(2025, 4, 1, 0, 0, 0), updated.getDateCreated());
        assertEquals(MaintenanceRequestStatus.IN_PROGRESS, updated.getStatus());
        assertEquals(MaintenanceRequestPriority.URGENT, updated.getPriority());
        assertEquals("Updated Property Nickname", updated.getProperty().getNickname());
        assertEquals("Updated Property Address", updated.getProperty().getAddress());
    }
}
