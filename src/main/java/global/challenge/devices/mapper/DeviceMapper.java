package global.challenge.devices.mapper;

import global.challenge.devices.model.dto.request.CreateDeviceRequestDTO;
import global.challenge.devices.model.dto.response.DeviceResponseDTO;
import global.challenge.devices.model.entity.Device;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * MapStruct mapper for converting between Device entities and DTOs.
 * Uses Spring component model for dependency injection.
 */
@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface DeviceMapper {

    /**
     * Converts CreateDeviceRequestDTO to Device entity.
     *
     * @param request the create request DTO
     * @return Device entity
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationTime", ignore = true)
    @Mapping(target = "lastModifiedTime", ignore = true)
    @Mapping(target = "version", ignore = true)
    Device toEntity(CreateDeviceRequestDTO request);

    /**
     * Converts Device entity to DeviceResponseDTO.
     *
     * @param device the device entity
     * @return DeviceResponseDTO
     */
    DeviceResponseDTO toResponseDTO(Device device);

    /**
     * Converts list of Device entities to list of DeviceResponseDTOs.
     *
     * @param devices list of device entities
     * @return list of DeviceResponseDTOs
     */
    List<DeviceResponseDTO> toResponseDTOList(List<Device> devices);
}
