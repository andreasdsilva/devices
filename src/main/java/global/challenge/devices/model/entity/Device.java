package global.challenge.devices.model.entity;

import global.challenge.devices.model.enums.DeviceState;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "devices",
        indexes = {
                @Index(name = "idx_device_brand", columnList = "brand"),
                @Index(name = "idx_device_state", columnList = "state")
        }
)
@EntityListeners(AuditingEntityListener.class)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "brand", nullable = false, length = 255)
    private String brand;

    @Enumerated(EnumType.STRING)
    @Column(name = "state", nullable = false, length = 20)
    private DeviceState state;

    @CreatedDate
    @Column(name = "creation_time", nullable = false, updatable = false)
    private LocalDateTime creationTime;

    @LastModifiedDate
    @Column(name = "last_modified_time")
    private LocalDateTime lastModifiedTime;

    @Version
    @Column(name = "version")
    private Long version;

    public boolean isInUse() {
        return this.state == DeviceState.IN_USE;
    }

    public boolean canUpdateNameOrBrand() {
        return !isInUse();
    }

    public boolean canBeDeleted() {
        return !isInUse();
    }

    public void updateState(DeviceState newState) {
        this.state = newState;
    }

    public void updateDetails(String name, String brand, DeviceState state) {
        if (!canUpdateNameOrBrand() && (!this.name.equals(name) || !this.brand.equals(brand))) {
            throw new IllegalStateException(
                    "Cannot update name or brand when device is in use");
        }
        this.name = name;
        this.brand = brand;
        this.state = state;
    }
}
