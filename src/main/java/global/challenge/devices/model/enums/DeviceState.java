package global.challenge.devices.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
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

    @JsonCreator
    public static DeviceState fromValue(String value) {
        if (value == null) {
            return null;
        }

        for (DeviceState state : DeviceState.values()) {
            if (state.value.equalsIgnoreCase(value)) {
                return state;
            }
            if (state.name().equalsIgnoreCase(value)) {
                return state;
            }
            if (state.name().replace("_", "-").equalsIgnoreCase(value)) {
                return state;
            }
        }

        throw new IllegalArgumentException(
                String.format("Invalid device state: '%s'. Valid values are: available, in-use, inactive", value)
        );
    }

    @Override
    public String toString() {
        return this.value;
    }
}
