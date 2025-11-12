package global.challenge.devices.model.dto.request;

import global.challenge.devices.model.enums.DeviceState;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for creating a new device")
public class CreateDeviceRequestDTO {

    @NotBlank(message = "Device name is required")
    @Size(min = 1, max = 255, message = "Name must be between 1 and 255 characters")
    @Schema(description = "Device name", example = "iPhone 15 Pro", required = true)
    private String name;

    @NotBlank(message = "Device brand is required")
    @Size(min = 1, max = 255, message = "Brand must be between 1 and 255 characters")
    @Schema(description = "Device brand", example = "Apple", required = true)
    private String brand;

    @NotNull(message = "Device state is required")
    @Schema(description = "Initial device state", example = "available", required = true)
    private DeviceState state;
}
