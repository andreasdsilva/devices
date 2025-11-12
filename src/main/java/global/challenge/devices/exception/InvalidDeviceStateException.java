package global.challenge.devices.exception;

public class InvalidDeviceStateException extends RuntimeException {

    public InvalidDeviceStateException(String message) {
        super(message);
    }

    public InvalidDeviceStateException(String currentState, String attemptedOperation) {
        super(String.format("Cannot %s: device is in state '%s'",
                attemptedOperation, currentState));
    }
}
