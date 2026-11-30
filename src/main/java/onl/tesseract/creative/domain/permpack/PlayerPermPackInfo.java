package onl.tesseract.creative.domain.permpack;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class PlayerPermPackInfo {

    private final UUID uuid;
    private Instant arceonExpirationDate;
    private Instant metaBrushExpirationDate;
    private Instant ezeditExpirationDate;

    public PlayerPermPackInfo(UUID uuid) {
        this(uuid, null, null, null);
    }

    public PlayerPermPackInfo(UUID uuid,
                              Instant arceonExpirationDate,
                              Instant metaBrushExpirationDate,
                              Instant ezeditExpirationDate) {
        this.uuid = uuid;
        this.arceonExpirationDate = arceonExpirationDate;
        this.metaBrushExpirationDate = metaBrushExpirationDate;
        this.ezeditExpirationDate = ezeditExpirationDate;
    }

    public UUID getUuid() {
        return uuid;
    }

    public Instant getArceonExpirationDate() {
        return arceonExpirationDate;
    }

    public void setArceonExpirationDate(Instant arceonExpirationDate) {
        this.arceonExpirationDate = arceonExpirationDate;
    }

    public Instant getMetaBrushExpirationDate() {
        return metaBrushExpirationDate;
    }

    public void setMetaBrushExpirationDate(Instant metaBrushExpirationDate) {
        this.metaBrushExpirationDate = metaBrushExpirationDate;
    }

    public Instant getEzeditExpirationDate() {
        return ezeditExpirationDate;
    }

    public void setEzeditExpirationDate(Instant ezeditExpirationDate) {
        this.ezeditExpirationDate = ezeditExpirationDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PlayerPermPackInfo other)) return false;
        return Objects.equals(uuid, other.uuid)
                && Objects.equals(arceonExpirationDate, other.arceonExpirationDate)
                && Objects.equals(metaBrushExpirationDate, other.metaBrushExpirationDate)
                && Objects.equals(ezeditExpirationDate, other.ezeditExpirationDate);
    }

    @Override
    public int hashCode() {
        int result = uuid.hashCode();
        result = result * 31 + (arceonExpirationDate == null ? 0 : arceonExpirationDate.hashCode());
        result = result * 31 + (metaBrushExpirationDate == null ? 0 : metaBrushExpirationDate.hashCode());
        result = result * 31 + (ezeditExpirationDate == null ? 0 : ezeditExpirationDate.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "PlayerPermPackInfo(uuid=" + uuid
                + ", arceonExpirationDate=" + arceonExpirationDate
                + ", metaBrushExpirationDate=" + metaBrushExpirationDate
                + ", ezeditExpirationDate=" + ezeditExpirationDate + ")";
    }
}
