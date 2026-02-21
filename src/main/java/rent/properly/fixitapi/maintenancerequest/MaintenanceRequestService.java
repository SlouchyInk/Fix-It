package rent.properly.fixitapi.maintenancerequest;

import rent.properly.fixitapi.Response;

public interface MaintenanceRequestService {
    MaintenanceRequestDto createMaintenanceRequest(MaintenanceRequestDto maintenanceRequestDto);
    Response<MaintenanceRequestDto> getAllMaintenanceRequests(int pageNo, int pageSize);
    MaintenanceRequestDto getMaintenanceRequestById(Long id);
    MaintenanceRequestDto updateMaintenanceRequest(Long id, MaintenanceRequestDto updatedMaintenanceRequest);
    void deleteMaintenanceRequest(Long id);
}
