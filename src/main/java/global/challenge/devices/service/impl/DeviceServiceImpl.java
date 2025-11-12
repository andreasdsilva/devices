package global.challenge.devices.service.impl;

import global.challenge.devices.exception.DeviceInUseException;
import global.challenge.devices.exception.DeviceNotFoundException;
import global.challenge.devices.mapper.DeviceMapper;
import global.challenge.devices.model.dto.request.CreateDeviceRequestDTO;
import global.challenge.devices.model.dto.request.PatchDeviceRequestDTO;
import global.challenge.devices.model.dto.request.UpdateDeviceRequestDTO;
import global.challenge.devices.model.dto.response.DeviceResponseDTO;
import global.challenge.devices.model.entity.Device;
import global.challenge.devices.model.enums.DeviceState;
import global.challenge.devices.repository.DeviceRepository;
import global.challenge.devices.service.DeviceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository deviceRepository;
    private final DeviceMapper deviceMapper;

    @Override
    public DeviceResponseDTO createDevice(CreateDeviceRequestDTO request) {
        log.debug("Creating device with name: {}", request.getName());

        Device device = deviceMapper.toEntity(request);
        Device savedDevice = deviceRepository.save(device);

        log.info("Device created successfully with ID: {}", savedDevice.getId());
        return deviceMapper.toResponseDTO(savedDevice);
    }

    @Override
    @Transactional(readOnly = true)
    public DeviceResponseDTO getDeviceById(UUID id) {
        log.debug("Fetching device with ID: {}", id);

        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException(id));

        return deviceMapper.toResponseDTO(device);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeviceResponseDTO> getAllDevices() {
        log.debug("Fetching all devices");

        List<Device> devices = deviceRepository.findAll();

        log.info("Found {} devices", devices.size());
        return deviceMapper.toResponseDTOList(devices);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeviceResponseDTO> getDevicesByBrand(String brand) {
        log.debug("Fetching devices by brand: {}", brand);

        List<Device> devices = deviceRepository.findByBrandIgnoreCase(brand);

        log.info("Found {} devices for brand: {}", devices.size(), brand);
        return deviceMapper.toResponseDTOList(devices);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeviceResponseDTO> getDevicesByState(DeviceState state) {
        log.debug("Fetching devices by state: {}", state);

        List<Device> devices = deviceRepository.findByState(state);

        log.info("Found {} devices with state: {}", devices.size(), state);
        return deviceMapper.toResponseDTOList(devices);
    }

    @Override
    public DeviceResponseDTO updateDevice(UUID id, UpdateDeviceRequestDTO request) {
        log.debug("Updating device with ID: {}", id);

        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException(id));

        // Validate business rules
        validateDeviceUpdate(device, request.getName(), request.getBrand());

        // Update device
        device.setName(request.getName());
        device.setBrand(request.getBrand());
        device.setState(request.getState());

        Device updatedDevice = deviceRepository.save(device);

        log.info("Device updated successfully: {}", id);
        return deviceMapper.toResponseDTO(updatedDevice);
    }

    @Override
    public DeviceResponseDTO patchDevice(UUID id, PatchDeviceRequestDTO request) {
        log.debug("Partially updating device with ID: {}", id);

        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException(id));

        if (request.hasName() || request.hasBrand()) {
            String newName = request.hasName() ? request.getName() : device.getName();
            String newBrand = request.hasBrand() ? request.getBrand() : device.getBrand();
            validateDeviceUpdate(device, newName, newBrand);
        }

        if (request.hasName()) {
            device.setName(request.getName());
        }
        if (request.hasBrand()) {
            device.setBrand(request.getBrand());
        }
        if (request.hasState()) {
            device.setState(request.getState());
        }

        Device updatedDevice = deviceRepository.save(device);

        log.info("Device partially updated successfully: {}", id);
        return deviceMapper.toResponseDTO(updatedDevice);
    }

    @Override
    public void deleteDevice(UUID id) {
        log.debug("Deleting device with ID: {}", id);

        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException(id));

        if (device.isInUse()) {
            throw new DeviceInUseException(id, "delete");
        }

        deviceRepository.delete(device);

        log.info("Device deleted successfully: {}", id);
    }

    /**
     * Validates if the device can be updated based on business rules.
     * Name and brand cannot be changed if device is in use.
     */
    private void validateDeviceUpdate(Device device, String newName, String newBrand) {
        if (device.isInUse()) {
            boolean nameChanged = !device.getName().equals(newName);
            boolean brandChanged = !device.getBrand().equals(newBrand);

            if (nameChanged || brandChanged) {
                throw new DeviceInUseException(device.getId(), "update name or brand of");
            }
        }
    }
}
