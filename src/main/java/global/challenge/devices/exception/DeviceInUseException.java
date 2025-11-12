package global.challenge.devices.exception;

import java.util.UUID;

public class DeviceInUseException extends RuntimeException {

    public DeviceInUseException(UUID id, String operation) {
        super(String.format("Cannot %s device with ID %s: device is currently in use",
                operation, id));
    }

    public DeviceInUseException(String message) {
        super(message);
    }
}
