package rent.properly.fixitapi.maintenancerequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import rent.properly.fixitapi.OnCreate;
import rent.properly.fixitapi.OnUpdate;
import rent.properly.fixitapi.Response;

@RestController
@RequestMapping("/api/maintenancerequests")
public class MaintenanceRequestController {

    private final MaintenanceRequestService maintenanceRequestService;

    public MaintenanceRequestController(MaintenanceRequestService maintenanceRequestService) {
        this.maintenanceRequestService = maintenanceRequestService;
    }

    @GetMapping()
    public ResponseEntity<Response<MaintenanceRequestDto>> getAllMaintenanceRequests(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize
    ) {
        return new ResponseEntity<>(maintenanceRequestService.getAllMaintenanceRequests(pageNo, pageSize), HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<MaintenanceRequestDto> getMaintenanceRequestById(@PathVariable Long id) {
        return ResponseEntity.ok(maintenanceRequestService.getMaintenanceRequestById(id));
    }

    @PostMapping()
    public ResponseEntity<MaintenanceRequestDto> createMaintenanceRequest(
            @Validated(OnCreate.class) @RequestBody MaintenanceRequestDto maintenanceRequest) {
        return new ResponseEntity<>(maintenanceRequestService.createMaintenanceRequest(maintenanceRequest), HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    public ResponseEntity<MaintenanceRequestDto> updateMaintenanceRequest(
            @Validated(OnUpdate.class) @PathVariable Long id, @RequestBody MaintenanceRequestDto dto) {
        return ResponseEntity.ok(maintenanceRequestService.updateMaintenanceRequest(id, dto));
    }

    @DeleteMapping("{id}")
    public ResponseEntity deleteMaintenanceRequest(@PathVariable Long id) {
        maintenanceRequestService.deleteMaintenanceRequest(id);
        return ResponseEntity.noContent().build();
    }
}
