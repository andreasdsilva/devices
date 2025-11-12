package global.challenge.devices.service.impl;

import global.challenge.devices.exception.DeviceInUseException;
import global.challenge.devices.exception.DeviceNotFoundException;
import global.challenge.devices.mapper.DeviceMapper;
import global.challenge.devices.model.dto.request.CreateDeviceRequestDTO;
import global.challenge.devices.model.dto.response.DeviceResponseDTO;
import global.challenge.devices.model.entity.Device;
import global.challenge.devices.model.enums.DeviceState;
import global.challenge.devices.repository.DeviceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeviceServiceImplTest {

    @Mock
    private DeviceRepository deviceRepository;

    @Mock
    private DeviceMapper deviceMapper;

    @InjectMocks
    private DeviceServiceImpl deviceService;

    private Device device;
    private CreateDeviceRequestDTO createRequest;
    private DeviceResponseDTO responseDTO;
    private UUID deviceId;

    @BeforeEach
    void setUp() {
        deviceId = UUID.randomUUID();

        device = Device.builder()
                .id(deviceId)
                .name("iPhone 15 Pro")
                .brand("Apple")
                .state(DeviceState.AVAILABLE)
                .build();

        createRequest = CreateDeviceRequestDTO.builder()
                .name("iPhone 15 Pro")
                .brand("Apple")
                .state(DeviceState.AVAILABLE)
                .build();

        responseDTO = DeviceResponseDTO.builder()
                .id(deviceId)
                .name("iPhone 15 Pro")
                .brand("Apple")
                .state(DeviceState.AVAILABLE)
                .build();
    }

    @Test
    void createDeviceShouldReturnCreatedDevice() {
        when(deviceMapper.toEntity(createRequest)).thenReturn(device);
        when(deviceRepository.save(device)).thenReturn(device);
        when(deviceMapper.toResponseDTO(device)).thenReturn(responseDTO);

        DeviceResponseDTO result = deviceService.createDevice(createRequest);

        assertNotNull(result);
        assertEquals("iPhone 15 Pro", result.getName());
        verify(deviceRepository).save(device);
    }

    @Test
    void getDeviceByIdWhenExistsShouldReturnDevice() {
        when(deviceRepository.findById(deviceId)).thenReturn(Optional.of(device));
        when(deviceMapper.toResponseDTO(device)).thenReturn(responseDTO);

        DeviceResponseDTO result = deviceService.getDeviceById(deviceId);

        assertNotNull(result);
        assertEquals(deviceId, result.getId());
    }

    @Test
    void getDeviceByIdWhenNotExistsShouldThrowException() {
        when(deviceRepository.findById(deviceId)).thenReturn(Optional.empty());

        assertThrows(DeviceNotFoundException.class, () -> deviceService.getDeviceById(deviceId));
    }

    @Test
    void deleteDeviceWhenInUseShouldThrowException() {
        device.setState(DeviceState.IN_USE);
        when(deviceRepository.findById(deviceId)).thenReturn(Optional.of(device));

        assertThrows(DeviceInUseException.class, () -> deviceService.deleteDevice(deviceId));
        verify(deviceRepository, never()).delete(any());
    }

    @Test
    void deleteDeviceWhenAvailableShouldDelete() {
        when(deviceRepository.findById(deviceId)).thenReturn(Optional.of(device));

        deviceService.deleteDevice(deviceId);

        verify(deviceRepository).delete(device);
    }
}
