package rent.properly.fixitapi.maintenancerequest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.*;
import rent.properly.fixitapi.FixItApiApplication;
import rent.properly.fixitapi.property.Property;
import rent.properly.fixitapi.property.PropertyRepository;
import tools.jackson.databind.ObjectMapper;

import javax.print.attribute.standard.Media;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@ExtendWith(SpringExtension.class)
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.MOCK,
        classes = FixItApiApplication.class)
@AutoConfigureMockMvc
@TestPropertySource(locations = "classpath:application-integrationtest.properties")
public class MaintenanceRequestControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private MaintenanceRequestRepository maintenanceRequestRepository;

    @Autowired
    private MaintenanceRequestMapper maintenanceRequestMapper;

    @Autowired
    private PropertyRepository propertyRepository;

    @BeforeEach
    void setUp() {
        maintenanceRequestRepository.deleteAll();
    }

    @Test
    void createMaintenanceRequest_shouldReturn201AndSaveToDatabase() throws Exception {
        Property property = new Property();
        property.setAddress("123 Main St");
        property.setNickname("Test Property");
        Property savedProperty = propertyRepository.save(property);

        MaintenanceRequestDto maintenanceRequestDto = new MaintenanceRequestDto();

        maintenanceRequestDto.setCost(BigDecimal.valueOf(150.0));
        maintenanceRequestDto.setDescription("test");
        maintenanceRequestDto.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        maintenanceRequestDto.setStatus(MaintenanceRequestStatus.OPEN);
        maintenanceRequestDto.setPriority(MaintenanceRequestPriority.HIGH);
        maintenanceRequestDto.setPropertyId(property.getId());


        mockMvc.perform(post("/api/maintenancerequests")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(maintenanceRequestDto)))

                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.cost", is(150.0)))
                .andExpect(jsonPath("$.description", is("test")))
                .andExpect(jsonPath("$.dateCreated", is("2024-04-01T00:00:00")))
                .andExpect(jsonPath("$.status", is(MaintenanceRequestStatus.OPEN.toString())))
                .andExpect(jsonPath("$.priority", is(MaintenanceRequestPriority.HIGH.toString())))
                .andExpect(jsonPath("$.id").exists());

        assert maintenanceRequestRepository.count() == 1;
    }

    @Test
    void getMaintenanceRequestById_shouldReturn200AndSaveToDatabase() throws Exception {
        Property property = new Property();
        property.setAddress("123 Main St");
        property.setNickname("Test Property");
        Property savedProperty = propertyRepository.save(property);

        MaintenanceRequest maintenanceRequest = new MaintenanceRequest();

        maintenanceRequest.setCost(BigDecimal.valueOf(150.0));
        maintenanceRequest.setDescription("test");
        maintenanceRequest.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        maintenanceRequest.setStatus(MaintenanceRequestStatus.OPEN);
        maintenanceRequest.setPriority(MaintenanceRequestPriority.HIGH);
        maintenanceRequest.setProperty(savedProperty);
        MaintenanceRequest savedMaintenanceRequest = maintenanceRequestRepository.save(maintenanceRequest);

        mockMvc.perform(get("/api/maintenancerequests/" + maintenanceRequest.getId())
        .contentType(MediaType.APPLICATION_JSON))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cost", is(150.0)))
                .andExpect(jsonPath("$.description", is("test")))
                .andExpect(jsonPath("$.dateCreated", is("2024-04-01T00:00:00")))
                .andExpect(jsonPath("$.status", is(MaintenanceRequestStatus.OPEN.toString())))
                .andExpect(jsonPath("$.priority", is(MaintenanceRequestPriority.HIGH.toString())))
                .andExpect(jsonPath("$.id", is(maintenanceRequest.getId().intValue())));
    }

    @Test
    void updateMaintenanceRequest_shouldReturn200AndUpdateDatabase() throws Exception {
        Property property = new Property();
        property.setAddress("123 Main St");
        property.setNickname("Test Property");
        Property savedProperty = propertyRepository.save(property);

        MaintenanceRequest maintenanceRequest = new MaintenanceRequest();
        maintenanceRequest.setCost(BigDecimal.valueOf(150.0));
        maintenanceRequest.setDescription("test");
        maintenanceRequest.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        maintenanceRequest.setStatus(MaintenanceRequestStatus.OPEN);
        maintenanceRequest.setPriority(MaintenanceRequestPriority.HIGH);
        maintenanceRequest.setProperty(savedProperty);
        MaintenanceRequest savedMaintenanceRequest = maintenanceRequestRepository.save(maintenanceRequest);

        MaintenanceRequestDto updated = new MaintenanceRequestDto();
        updated.setStatus(MaintenanceRequestStatus.IN_PROGRESS);

        mockMvc.perform(put("/api/maintenancerequests/" + savedMaintenanceRequest.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updated)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is(MaintenanceRequestStatus.IN_PROGRESS.toString())));

        MaintenanceRequest updatedRequest = maintenanceRequestRepository.findById(savedMaintenanceRequest.getId()).get();

        assertEquals(MaintenanceRequestStatus.IN_PROGRESS, updatedRequest.getStatus());
    }

    @Test
    void deleteMaintenanceRequest_shouldReturn204AndDeleteFromDatabase() throws Exception{
        Property property = new Property();
        property.setAddress("123 Main St");
        property.setNickname("Test Property");
        Property savedProperty = propertyRepository.save(property);

        MaintenanceRequest maintenanceRequest = new MaintenanceRequest();
        maintenanceRequest.setCost(BigDecimal.valueOf(150.0));
        maintenanceRequest.setDescription("test");
        maintenanceRequest.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        maintenanceRequest.setStatus(MaintenanceRequestStatus.OPEN);
        maintenanceRequest.setPriority(MaintenanceRequestPriority.HIGH);
        maintenanceRequest.setProperty(savedProperty);
        MaintenanceRequest savedMaintenanceRequest = maintenanceRequestRepository.save(maintenanceRequest);

        mockMvc.perform(delete("/api/maintenancerequests/" + savedMaintenanceRequest.getId()))
                .andExpect(status().isNoContent());

        assertEquals(0, maintenanceRequestRepository.count());
        assert !maintenanceRequestRepository.existsById(savedMaintenanceRequest.getId());
    }

    @Test
    void createMaintenanceRequest_withMissingProperty_shouldReturn400() throws Exception {
        MaintenanceRequestDto maintenanceRequestDto = new MaintenanceRequestDto();
        maintenanceRequestDto.setCost(BigDecimal.valueOf(150.0));
        maintenanceRequestDto.setDescription("test");
        maintenanceRequestDto.setDateCreated(LocalDateTime.of(2024, 4, 1, 0, 0, 0));
        maintenanceRequestDto.setStatus(MaintenanceRequestStatus.OPEN);
        maintenanceRequestDto.setPriority(MaintenanceRequestPriority.HIGH);

        mockMvc.perform(post("/api/maintenancerequests")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(maintenanceRequestDto)))
                .andExpect(status().isBadRequest());
    }

}
