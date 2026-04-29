package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private UUID id;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getVehicleId() {
        return VehicleId;
    }

    public void setVehicleId(UUID vehicleId) {
        VehicleId = vehicleId;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public UUID getSlotId() {
        return slotId;
    }

    public void setSlotId(UUID slotId) {
        this.slotId = slotId;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }

    private UUID VehicleId;
    private boolean isActive;
    private UUID slotId;
    private LocalDateTime localDateTime;

}
