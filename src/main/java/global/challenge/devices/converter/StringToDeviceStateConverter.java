package global.challenge.devices.config;

import global.challenge.devices.model.enums.DeviceState;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToDeviceStateConverter implements Converter<String, DeviceState> {

    @Override
    public DeviceState convert(String source) {
        try {
            return DeviceState.fromValue(source);
        } catch (IllegalArgumentException e) {
            try {
                return DeviceState.valueOf(source.toUpperCase().replace("-", "_"));
            } catch (IllegalArgumentException ex) {
                throw new IllegalArgumentException(
                        String.format("Invalid device state: '%s'. Valid values are: AVAILABLE, IN_USE, INACTIVE", source)
                );
            }
        }
    }
}
