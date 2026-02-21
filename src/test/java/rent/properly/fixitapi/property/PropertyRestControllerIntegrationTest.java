package rent.properly.fixitapi.property;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import rent.properly.fixitapi.FixItApiApplication;
import tools.jackson.databind.ObjectMapper;

import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.MOCK,
        classes = FixItApiApplication.class)
@AutoConfigureMockMvc
@TestPropertySource(locations = "classpath:application-integrationtest.properties")
public class PropertyRestControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        propertyRepository.deleteAll();
    }

    @Test
    void createProperty_shouldReturn201AndSavetoDatabase() throws Exception {
        PropertyDto propertyDto = new PropertyDto();
        propertyDto.setAddress("123 Main Street");
        propertyDto.setNickname("Downtown Townhome");

        mockMvc.perform(post("/api/properties")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(propertyDto)))

                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.address", is("123 Main Street")))
                .andExpect(jsonPath("$.nickname", is("Downtown Townhome")))
                .andExpect(jsonPath("$.id").exists());

        assert propertyRepository.count() == 1;
    }

    @Test
    void getPropertyById_shouldReturn200AndPropertyData() throws Exception {
        Property property = new Property();
        property.setAddress("123 Main Street");
        property.setNickname("Downtown Townhome");
        Property saved = propertyRepository.save(property);

        mockMvc.perform(get("/api/properties/" + saved.getId())
                .contentType(MediaType.APPLICATION_JSON))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.address", is("123 Main Street")))
                .andExpect(jsonPath("$.nickname", is("Downtown Townhome")))
                .andExpect(jsonPath("$.id", is(saved.getId().intValue())));
    }

    @Test
    void updateProperty_shouldReturn200AndUpdateDatabase() throws Exception {
        Property property = new Property();
        property.setAddress("123 Main Street");
        property.setNickname("Downtown Townhome");
        Property saved = propertyRepository.save(property);

        PropertyDto updated = new PropertyDto();
        updated.setAddress("456 Main Street");
        updated.setNickname("Downtown Townhome");

        mockMvc.perform(put("/api/properties/" + saved.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updated)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.address", is("456 Main Street")))
                .andExpect(jsonPath("$.nickname", is("Downtown Townhome")));

        Property updatedProperty = propertyRepository.findById(saved.getId()).get();

        assertEquals("456 Main Street", updatedProperty.getAddress());
        assertEquals("Downtown Townhome", updatedProperty.getNickname());
    }

    @Test
    void deleteProperty_shouldReturn204AndDeleteFromDatabase() throws Exception {
        Property property = new Property();
        property.setAddress("123 Main Street");
        property.setNickname("Downtown Townhome");
        Property saved = propertyRepository.save(property);

        mockMvc.perform(delete("/api/properties/" + saved.getId()))
                .andExpect(status().isNoContent());

        assertEquals(0, propertyRepository.count());
        assert !propertyRepository.existsById(saved.getId());
    }

    @Test
    void createProperty_withMissingAddress_shouldReturn400() throws Exception {
        PropertyDto propertyDto = new PropertyDto();
        propertyDto.setNickname("Downtown Townhome");

        mockMvc.perform(post("/api/properties")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(propertyDto)))
                .andExpect(status().isBadRequest());
    }
}
