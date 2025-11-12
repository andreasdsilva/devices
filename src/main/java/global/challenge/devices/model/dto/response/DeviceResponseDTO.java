package global.challenge.devices.model.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import global.challenge.devices.model.enums.DeviceState;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Device response payload")
public class DeviceResponseDTO {

    @Schema(description = "Unique device identifier",
            example = "550e8400-e29b-41d4-a716-446655440000")
    private UUID id;

    @Schema(description = "Device name", example = "iPhone 15 Pro")
    private String name;

    @Schema(description = "Device brand", example = "Apple")
    private String brand;

    @Schema(description = "Current device state", example = "available")
    private DeviceState state;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(description = "Device creation timestamp",
            example = "2024-11-10T14:30:00")
    private LocalDateTime creationTime;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(description = "Last modification timestamp",
            example = "2024-11-10T15:45:00")
    private LocalDateTime lastModifiedTime;
}
