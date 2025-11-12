package global.challenge.devices.controller;

import global.challenge.devices.model.dto.request.CreateDeviceRequestDTO;
import global.challenge.devices.model.dto.request.PatchDeviceRequestDTO;
import global.challenge.devices.model.dto.request.UpdateDeviceRequestDTO;
import global.challenge.devices.model.dto.response.DeviceResponseDTO;
import global.challenge.devices.model.enums.DeviceState;
import global.challenge.devices.service.DeviceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/devices")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Devices", description = "Device management API")
public class DeviceController {

    private final DeviceService deviceService;

    @Operation(
            summary = "Create a new device",
            description = "Creates a new device with the provided information"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Device created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "409", description = "Device already exists")
    })
    @PostMapping
    public ResponseEntity<DeviceResponseDTO> createDevice(
            @Valid @RequestBody CreateDeviceRequestDTO request) {
        log.info("Creating new device: {}", request.getName());
        DeviceResponseDTO response = deviceService.createDevice(request);
        log.info("Device created successfully with ID: {}", response.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Get device by ID",
            description = "Retrieves a single device by its unique identifier"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Device found"),
            @ApiResponse(responseCode = "404", description = "Device not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<DeviceResponseDTO> getDeviceById(
            @Parameter(description = "Device ID") @PathVariable UUID id) {
        log.info("Fetching device with ID: {}", id);
        DeviceResponseDTO response = deviceService.getDeviceById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Get all devices",
            description = "Retrieves a list of all devices"
    )
    @ApiResponse(responseCode = "200", description = "List of devices retrieved successfully")
    @GetMapping
    public ResponseEntity<List<DeviceResponseDTO>> getAllDevices() {
        log.info("Fetching all devices");
        List<DeviceResponseDTO> devices = deviceService.getAllDevices();
        return ResponseEntity.ok(devices);
    }

    @Operation(
            summary = "Get devices by brand",
            description = "Retrieves all devices from a specific brand"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Devices retrieved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid brand parameter")
    })
    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<DeviceResponseDTO>> getDevicesByBrand(
            @Parameter(description = "Device brand") @PathVariable String brand) {
        log.info("Fetching devices by brand: {}", brand);
        List<DeviceResponseDTO> devices = deviceService.getDevicesByBrand(brand);
        return ResponseEntity.ok(devices);
    }

    @Operation(
            summary = "Get devices by state",
            description = "Retrieves all devices with a specific state (available, in-use, inactive)"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Devices retrieved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid state parameter")
    })
    @GetMapping("/state/{state}")
    public ResponseEntity<List<DeviceResponseDTO>> getDevicesByState(
            @Parameter(description = "Device state") @PathVariable DeviceState state) {
        log.info("Fetching devices by state: {}", state);
        List<DeviceResponseDTO> devices = deviceService.getDevicesByState(state);
        return ResponseEntity.ok(devices);
    }

    @Operation(
            summary = "Fully update a device",
            description = "Updates all fields of an existing device (except creation time). " +
                    "Name and brand cannot be updated if device is in use."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Device updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data or business rule violation"),
            @ApiResponse(responseCode = "404", description = "Device not found"),
            @ApiResponse(responseCode = "409", description = "Device is in use and cannot be fully updated")
    })
    @PutMapping("/{id}")
    public ResponseEntity<DeviceResponseDTO> updateDevice(
            @Parameter(description = "Device ID") @PathVariable UUID id,
            @Valid @RequestBody UpdateDeviceRequestDTO request) {
        log.info("Updating device with ID: {}", id);
        DeviceResponseDTO response = deviceService.updateDevice(id, request);
        log.info("Device updated successfully: {}", id);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Partially update a device",
            description = "Updates specific fields of an existing device. " +
                    "Creation time cannot be updated. " +
                    "Name and brand cannot be updated if device is in use."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Device partially updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data or business rule violation"),
            @ApiResponse(responseCode = "404", description = "Device not found"),
            @ApiResponse(responseCode = "409", description = "Device is in use and restricted fields cannot be updated")
    })
    @PatchMapping("/{id}")
    public ResponseEntity<DeviceResponseDTO> patchDevice(
            @Parameter(description = "Device ID") @PathVariable UUID id,
            @Valid @RequestBody PatchDeviceRequestDTO request) {
        log.info("Partially updating device with ID: {}", id);
        DeviceResponseDTO response = deviceService.patchDevice(id, request);
        log.info("Device partially updated successfully: {}", id);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Delete a device",
            description = "Deletes a device by its ID. In-use devices cannot be deleted."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Device deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Device not found"),
            @ApiResponse(responseCode = "409", description = "Device is in use and cannot be deleted")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDevice(
            @Parameter(description = "Device ID") @PathVariable UUID id) {
        log.info("Deleting device with ID: {}", id);
        deviceService.deleteDevice(id);
        log.info("Device deleted successfully: {}", id);
        return ResponseEntity.noContent().build();
    }
}
