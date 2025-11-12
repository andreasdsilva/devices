package global.challenge.devices.model.enums;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum DeviceState {
    AVAILABLE("available"),
    IN_USE("in-use"),
    INACTIVE("inactive");

    @JsonValue
    private final String value;

    DeviceState(String value) {
        this.value = value;
    }

    public static DeviceState fromValue(String value) {
        for (DeviceState state : DeviceState.values()) {
            if (state.value.equalsIgnoreCase(value)) {
                return state;
            }
        }
        throw new IllegalArgumentException("Invalid device state: " + value);
    }

    @Override
    public String toString() {
        return this.value;
    }
}
