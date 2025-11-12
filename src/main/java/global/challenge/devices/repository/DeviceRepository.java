package global.challenge.devices.repository;

import global.challenge.devices.model.entity.Device;
import global.challenge.devices.model.enums.DeviceState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repository interface for Device entity.
 * Provides data access methods for device management.
 */
@Repository
public interface DeviceRepository extends JpaRepository<Device, UUID> {

    /**
     * Finds all devices by brand (case-insensitive).
     *
     * @param brand the device brand
     * @return list of devices
     */
    List<Device> findByBrandIgnoreCase(String brand);

    /**
     * Finds all devices by state.
     *
     * @param state the device state
     * @return list of devices
     */
    List<Device> findByState(DeviceState state);
}
