package rent.properly.fixitapi.maintenancerequest;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import rent.properly.fixitapi.Response;
import rent.properly.fixitapi.exception.ResourceNotFoundException;
import rent.properly.fixitapi.property.Property;
import rent.properly.fixitapi.property.PropertyRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MaintenanceRequestServiceImpl implements MaintenanceRequestService {

    private final MaintenanceRequestRepository maintenanceRequestRepository;
    private final PropertyRepository propertyRepository;
    private final MaintenanceRequestMapper maintenanceRequestMapper;

    public MaintenanceRequestServiceImpl(MaintenanceRequestRepository maintenanceRequestRepository, PropertyRepository propertyRepository, MaintenanceRequestMapper maintenanceRequestMapper) {
        this.maintenanceRequestRepository = maintenanceRequestRepository;
        this.propertyRepository = propertyRepository;
        this.maintenanceRequestMapper = maintenanceRequestMapper;
    }

    @Override
    public MaintenanceRequestDto createMaintenanceRequest(MaintenanceRequestDto maintenanceRequestDto) {
        Property property = propertyRepository.findById(maintenanceRequestDto.getPropertyId())
                .orElseThrow(() -> new ResourceNotFoundException("Property", maintenanceRequestDto.getPropertyId()));

        MaintenanceRequest maintenanceRequest = maintenanceRequestMapper.toEntity(maintenanceRequestDto);
        maintenanceRequest.setProperty(property);
        maintenanceRequest.setDateCreated(LocalDateTime.now());

        MaintenanceRequest savedMaintenanceRequest = maintenanceRequestRepository.save(maintenanceRequest);

        return maintenanceRequestMapper.toDto(savedMaintenanceRequest);
    }

    @Override
    public Response<MaintenanceRequestDto> getAllMaintenanceRequests(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<MaintenanceRequest> maintenanceRequests = maintenanceRequestRepository.findAll(pageable);

        List<MaintenanceRequest> maintenanceRequestList = maintenanceRequests.getContent();
        List<MaintenanceRequestDto> content = maintenanceRequestList.stream()
                .map(maintenanceRequest -> maintenanceRequestMapper.toDto(maintenanceRequest))
                .collect(Collectors.toList());

        Response<MaintenanceRequestDto> maintenanceRequestResponse = new Response<>();

        maintenanceRequestResponse.setContent(content);
        maintenanceRequestResponse.setPageNo(maintenanceRequests.getNumber());
        maintenanceRequestResponse.setPageSize(maintenanceRequests.getSize());
        maintenanceRequestResponse.setTotalPages(maintenanceRequests.getTotalPages());
        maintenanceRequestResponse.setTotalElements(maintenanceRequests.getTotalElements());
        maintenanceRequestResponse.setLast(maintenanceRequests.isLast());

        return maintenanceRequestResponse;
    }

    @Override
    public MaintenanceRequestDto getMaintenanceRequestById(Long id) {
        MaintenanceRequest maintenanceRequest = maintenanceRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MaintenanceRequest", id));
        return maintenanceRequestMapper.toDto(maintenanceRequest);
    }

    @Transactional
    @Override
    public MaintenanceRequestDto updateMaintenanceRequest(Long id, MaintenanceRequestDto updatedMaintenanceRequest) {
        MaintenanceRequest maintenanceRequest = maintenanceRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MaintenanceRequest", id));

        if (updatedMaintenanceRequest.getDescription() != null) {
            maintenanceRequest.setDescription(updatedMaintenanceRequest.getDescription());
        }
        if (updatedMaintenanceRequest.getStatus() != null) {
            maintenanceRequest.setStatus(updatedMaintenanceRequest.getStatus());
        }
        if (updatedMaintenanceRequest.getPriority() != null) {
            maintenanceRequest.setPriority(updatedMaintenanceRequest.getPriority());
        }
        if (updatedMaintenanceRequest.getCost() != null) {
            maintenanceRequest.setCost(updatedMaintenanceRequest.getCost());
        }

        maintenanceRequest.setDateUpdated(LocalDateTime.now());

        MaintenanceRequest updatedMaintenanceRequestEntity = maintenanceRequestRepository.save(maintenanceRequest);
        return maintenanceRequestMapper.toDto(updatedMaintenanceRequestEntity);
    }

    @Transactional
    @Override
    public void deleteMaintenanceRequest(Long id) {
        MaintenanceRequest maintenanceRequest = maintenanceRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MaintenanceRequest", id));
        maintenanceRequestRepository.delete(maintenanceRequest);
    }

}
