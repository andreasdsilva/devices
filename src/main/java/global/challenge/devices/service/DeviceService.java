package global.challenge.devices.service;

import global.challenge.devices.model.dto.request.CreateDeviceRequestDTO;
import global.challenge.devices.model.dto.request.PatchDeviceRequestDTO;
import global.challenge.devices.model.dto.request.UpdateDeviceRequestDTO;
import global.challenge.devices.model.dto.response.DeviceResponseDTO;
import global.challenge.devices.model.enums.DeviceState;

import java.util.List;
import java.util.UUID;

/**
 * Service interface for managing Device operations.
 * Defines the contract for device business logic.
 */
public interface DeviceService {

    /**
     * Creates a new device.
     *
     * @param request the device creation request
     * @return the created device response
     */
    DeviceResponseDTO createDevice(CreateDeviceRequestDTO request);

    /**
     * Retrieves a device by its ID.
     *
     * @param id the device ID
     * @return the device response
     * @throws global.challenge.devices.exception.DeviceNotFoundException if device not found
     */
    DeviceResponseDTO getDeviceById(UUID id);

    /**
     * Retrieves all devices.
     *
     * @return list of all devices
     */
    List<DeviceResponseDTO> getAllDevices();

    /**
     * Retrieves all devices by brand.
     *
     * @param brand the device brand
     * @return list of devices with the specified brand
     */
    List<DeviceResponseDTO> getDevicesByBrand(String brand);

    /**
     * Retrieves all devices by state.
     *
     * @param state the device state
     * @return list of devices with the specified state
     */
    List<DeviceResponseDTO> getDevicesByState(DeviceState state);

    /**
     * Fully updates an existing device.
     * Name and brand cannot be updated if device is in use.
     *
     * @param id the device ID
     * @param request the update request
     * @return the updated device response
     * @throws global.challenge.devices.exception.DeviceNotFoundException if device not found
     * @throws global.challenge.devices.exception.DeviceInUseException if device is in use and name/brand update attempted
     */
    DeviceResponseDTO updateDevice(UUID id, UpdateDeviceRequestDTO request);

    /**
     * Partially updates an existing device.
     * Name and brand cannot be updated if device is in use.
     *
     * @param id the device ID
     * @param request the patch request
     * @return the updated device response
     * @throws global.challenge.devices.exception.DeviceNotFoundException if device not found
     * @throws global.challenge.devices.exception.DeviceInUseException if device is in use and name/brand update attempted
     */
    DeviceResponseDTO patchDevice(UUID id, PatchDeviceRequestDTO request);

    /**
     * Deletes a device by its ID.
     * In-use devices cannot be deleted.
     *
     * @param id the device ID
     * @throws global.challenge.devices.exception.DeviceNotFoundException if device not found
     * @throws global.challenge.devices.exception.DeviceInUseException if device is in use
     */
    void deleteDevice(UUID id);
}
