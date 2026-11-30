package onl.tesseract.creative.domain.rank;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public final class PlayerRankInfo {

    private final UUID uuid;
    private PlayerRank playerRank;
    private StaffRank staffRank;
    private LocalDateTime prestigeRank;

    public PlayerRankInfo(UUID uuid) {
        this(uuid, PlayerRank.APPRENTI, null, null);
    }

    public PlayerRankInfo(UUID uuid, PlayerRank playerRank, StaffRank staffRank, LocalDateTime prestigeRank) {
        this.uuid = uuid;
        this.playerRank = playerRank;
        this.staffRank = staffRank;
        this.prestigeRank = prestigeRank;
    }

    public UUID getUuid() {
        return uuid;
    }

    public PlayerRank getPlayerRank() {
        return playerRank;
    }

    public void setPlayerRank(PlayerRank playerRank) {
        this.playerRank = playerRank;
    }

    public StaffRank getStaffRank() {
        return staffRank;
    }

    public void setStaffRank(StaffRank staffRank) {
        this.staffRank = staffRank;
    }

    public LocalDateTime getPrestigeRank() {
        return prestigeRank;
    }

    public void setPrestigeRank(LocalDateTime prestigeRank) {
        this.prestigeRank = prestigeRank;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PlayerRankInfo other)) return false;
        return Objects.equals(uuid, other.uuid)
                && playerRank == other.playerRank
                && staffRank == other.staffRank
                && Objects.equals(prestigeRank, other.prestigeRank);
    }

    @Override
    public int hashCode() {
        int result = uuid.hashCode();
        result = result * 31 + playerRank.hashCode();
        result = result * 31 + (staffRank == null ? 0 : staffRank.hashCode());
        result = result * 31 + (prestigeRank == null ? 0 : prestigeRank.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "PlayerRankInfo(uuid=" + uuid
                + ", playerRank=" + playerRank
                + ", staffRank=" + staffRank
                + ", prestigeRank=" + prestigeRank + ")";
    }
}
