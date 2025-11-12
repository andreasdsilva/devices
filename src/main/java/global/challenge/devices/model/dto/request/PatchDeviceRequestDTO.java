package global.challenge.devices.model.dto.request;

import global.challenge.devices.model.enums.DeviceState;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for partially updating a device")
public class PatchDeviceRequestDTO {

    @Size(min = 1, max = 255, message = "Name must be between 1 and 255 characters")
    @Schema(description = "Device name (optional)", example = "iPhone 16 Pro")
    private String name;

    @Size(min = 1, max = 255, message = "Brand must be between 1 and 255 characters")
    @Schema(description = "Device brand (optional)", example = "Apple")
    private String brand;

    @Schema(description = "Device state (optional)", example = "inactive")
    private DeviceState state;

    public boolean hasName() {
        return name != null && !name.isBlank();
    }

    public boolean hasBrand() {
        return brand != null && !brand.isBlank();
    }

    public boolean hasState() {
        return state != null;
    }
}
