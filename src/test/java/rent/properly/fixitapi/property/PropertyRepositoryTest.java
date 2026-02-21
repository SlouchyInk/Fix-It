package rent.properly.fixitapi.property;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class PropertyRepositoryTest {

    @Autowired
    private PropertyRepository propertyRepository;

    @Test
    void saveProperty_shouldPersistToDatabase() {
        Property property = new Property();
        property.setAddress("123 Main Street");
        property.setNickname("Downtown Townhome");

        Property saved = propertyRepository.save(property);

        assertNotNull(saved.getId());
        assertEquals("123 Main Street", saved.getAddress());
        assertEquals("Downtown Townhome", saved.getNickname());
    }

    @Test
    void findById_whenPropertyExists_shouldReturnProperty() {
        Property property = new Property();
        property.setAddress("123 Main Street");
        Property saved = propertyRepository.save(property);

        Optional<Property> found = propertyRepository.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("123 Main Street", found.get().getAddress());
        assertEquals(saved.getId(), found.get().getId());
    }

    @Test
    void findById_whenPropertyDoesNotExist_shouldReturnEmpty() {
        Optional<Property> found = propertyRepository.findById(12345L);

        assertFalse(found.isPresent());
    }

    @Test
    void findAll_shouldReturnAllProperties() {
        Property property1 = new Property();
        property1.setAddress("123 Main Street");
        propertyRepository.save(property1);

        Property property2 = new Property();
        property2.setAddress("456 Park Avenue");
        propertyRepository.save(property2);

        assertEquals(2, propertyRepository.findAll().size());
    }

    @Test
    void deleteById_shouldDeleteProperty() {
        Property property = new Property();
        property.setAddress("123 Main Street");
        Property saved = propertyRepository.save(property);

        propertyRepository.deleteById(saved.getId());
        assertEquals(0, propertyRepository.findAll().size());
    }

    @Test
    void updateProperty_shouldPersistChanges() {
        Property property = new Property();
        property.setAddress("Original Address");
        property.setNickname("Original Nickname");
        Property saved = propertyRepository.save(property);

        saved.setAddress("Updated Address");
        saved.setNickname("Updated Nickname");
        propertyRepository.save(saved);

        Property updated = propertyRepository.findById(saved.getId()).get();
        assertEquals("Updated Address", updated.getAddress());
        assertEquals("Updated Nickname", updated.getNickname());
    }
}
