package global.challenge.devices.controller;

import global.challenge.devices.model.dto.request.CreateDeviceRequestDTO;
import global.challenge.devices.model.dto.request.UpdateDeviceRequestDTO;
import global.challenge.devices.model.enums.DeviceState;
import global.challenge.devices.repository.DeviceRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@DisplayName("Device Controller Integration Tests")
class DeviceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private DeviceRepository deviceRepository;

    @BeforeEach
    void setUp() {
        deviceRepository.deleteAll();
    }

    @Test
    @DisplayName("Should create device with valid data")
    void createDeviceWithValidDataShouldReturn201() throws Exception {
        CreateDeviceRequestDTO request = CreateDeviceRequestDTO.builder()
                .name("iPhone 15 Pro")
                .brand("Apple")
                .state(DeviceState.AVAILABLE)
                .build();

        mockMvc.perform(post("/api/v1/devices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("iPhone 15 Pro"))
                .andExpect(jsonPath("$.brand").value("Apple"))
                .andExpect(jsonPath("$.state").value("available"))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.creationTime").exists());
    }

    @Test
    @DisplayName("Should return 400 when creating device with blank name")
    void createDeviceWithBlankNameShouldReturn400() throws Exception {
        CreateDeviceRequestDTO request = CreateDeviceRequestDTO.builder()
                .name("")
                .brand("Apple")
                .state(DeviceState.AVAILABLE)
                .build();

        mockMvc.perform(post("/api/v1/devices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Failed"))
                .andExpect(jsonPath("$.fieldErrors.name").exists());
    }

    @Test
    @DisplayName("Should return 400 when creating device without required fields")
    void createDeviceWithMissingFieldsShouldReturn400() throws Exception {
        CreateDeviceRequestDTO request = CreateDeviceRequestDTO.builder()
                .name("iPhone 15 Pro")
                .build();

        mockMvc.perform(post("/api/v1/devices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andDo(print())
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Should get all devices")
    void getAllDevicesShouldReturn200() throws Exception {
        createTestDevice("iPhone 15", "Apple", DeviceState.AVAILABLE);
        createTestDevice("Galaxy S24", "Samsung", DeviceState.IN_USE);

        mockMvc.perform(get("/api/v1/devices"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").exists())
                .andExpect(jsonPath("$[1].name").exists());
    }

    @Test
    @DisplayName("Should get device by ID when exists")
    void getDeviceByIdWhenExistsShouldReturn200() throws Exception {
        String deviceId = createTestDevice("MacBook Pro", "Apple", DeviceState.AVAILABLE);

        mockMvc.perform(get("/api/v1/devices/" + deviceId))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(deviceId))
                .andExpect(jsonPath("$.name").value("MacBook Pro"))
                .andExpect(jsonPath("$.brand").value("Apple"));
    }

    @Test
    @DisplayName("Should return 404 when device not found")
    void getDeviceByIdWhenNotExistsShouldReturn404() throws Exception {
        String nonExistentId = "550e8400-e29b-41d4-a716-446655440000";

        mockMvc.perform(get("/api/v1/devices/" + nonExistentId))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    @DisplayName("Should get devices by brand")
    void getDevicesByBrandShouldReturn200() throws Exception {
        createTestDevice("iPhone 15", "Apple", DeviceState.AVAILABLE);
        createTestDevice("MacBook Pro", "Apple", DeviceState.IN_USE);
        createTestDevice("Galaxy S24", "Samsung", DeviceState.AVAILABLE);

        mockMvc.perform(get("/api/v1/devices/brand/Apple"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].brand").value("Apple"))
                .andExpect(jsonPath("$[1].brand").value("Apple"));
    }

    @Test
    @DisplayName("Should get devices by state")
    void getDevicesByStateShouldReturn200() throws Exception {
        createTestDevice("Device 1", "Brand A", DeviceState.AVAILABLE);
        createTestDevice("Device 2", "Brand B", DeviceState.AVAILABLE);
        createTestDevice("Device 3", "Brand C", DeviceState.IN_USE);

        mockMvc.perform(get("/api/v1/devices/state/AVAILABLE"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].state").value("available"))
                .andExpect(jsonPath("$[1].state").value("available"));
    }

    @Test
    @DisplayName("Should update device when not in use")
    void updateDeviceWhenNotINUSEShouldReturn200() throws Exception {
        String deviceId = createTestDevice("iPad Pro", "Apple", DeviceState.AVAILABLE);

        UpdateDeviceRequestDTO updateRequest = UpdateDeviceRequestDTO.builder()
                .name("iPad Pro 12.9")
                .brand("Apple")
                .state(DeviceState.INACTIVE)
                .build();

        mockMvc.perform(put("/api/v1/devices/" + deviceId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("iPad Pro 12.9"))
                .andExpect(jsonPath("$.state").value("inactive"));
    }

    @Test
    @DisplayName("Should return 409 when updating name of in-use device")
    void updateDeviceWhenINUSEShouldReturn409() throws Exception {
        String deviceId = createTestDevice("Surface Pro", "Microsoft", DeviceState.IN_USE);

        UpdateDeviceRequestDTO updateRequest = UpdateDeviceRequestDTO.builder()
                .name("Surface Pro 10")
                .brand("Microsoft")
                .state(DeviceState.IN_USE)
                .build();

        mockMvc.perform(put("/api/v1/devices/" + deviceId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andDo(print())
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("Conflict"));
    }

    @Test
    @DisplayName("Should delete device when not in use")
    void deleteDeviceWhenNotINUSEShouldReturn204() throws Exception {
        String deviceId = createTestDevice("Pixel 8", "Google", DeviceState.AVAILABLE);

        mockMvc.perform(delete("/api/v1/devices/" + deviceId))
                .andDo(print())
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/v1/devices/" + deviceId))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Should return 409 when deleting in-use device")
    void deleteDeviceWhenINUSEShouldReturn409() throws Exception {
        String deviceId = createTestDevice("ThinkPad X1", "Lenovo", DeviceState.IN_USE);

        mockMvc.perform(delete("/api/v1/devices/" + deviceId))
                .andDo(print())
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("Conflict"));
    }

    private String createTestDevice(String name, String brand, DeviceState state) throws Exception {
        CreateDeviceRequestDTO request = CreateDeviceRequestDTO.builder()
                .name(name)
                .brand(brand)
                .state(state)
                .build();

        MvcResult result = mockMvc.perform(post("/api/v1/devices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn();

        String responseJson = result.getResponse().getContentAsString();
        return objectMapper.readTree(responseJson).get("id").asText();
    }
}
