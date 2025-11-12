package global.challenge.devices.exception;

import java.util.UUID;

public class DeviceNotFoundException extends RuntimeException {

    public DeviceNotFoundException(UUID id) {
        super(String.format("Device not found with ID: %s", id));
    }

    public DeviceNotFoundException(String message) {
        super(message);
    }
}
