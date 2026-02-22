package rent.properly.fixitapi.property;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import rent.properly.fixitapi.OnCreate;
import rent.properly.fixitapi.Response;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {
    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping()
    public ResponseEntity<Response<PropertyDto>> getAllProperties(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pagesize
    ) {
        return new ResponseEntity<>(propertyService.getAllProperties(pageNo, pagesize), HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<PropertyDto> getPropertyById(@PathVariable Long id) {
        return ResponseEntity.ok(propertyService.getPropertyById(id));
    }

    @PostMapping()
    public ResponseEntity<PropertyDto> createProperty(
            @Validated(OnCreate.class) @RequestBody PropertyDto propertyDto) {
        return new ResponseEntity<>(propertyService.createProperty(propertyDto), HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    public ResponseEntity<PropertyDto> updateProperty(@PathVariable Long id, @RequestBody PropertyDto updatedProperty) {
        return ResponseEntity.ok(propertyService.updateProperty(id, updatedProperty));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long id) {
        propertyService.deleteProperty(id);
        return ResponseEntity.noContent().build();
    }
}
