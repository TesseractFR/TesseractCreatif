package onl.tesseract.creative.repository.hibernate.rank.entity;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.domain.rank.PlayerRankInfo;
import onl.tesseract.creative.domain.rank.StaffRank;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "t_player_ranks")
@Cacheable
@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class PlayerRankInfoEntity {

    @Id
    @Column(updatable = false, nullable = false, columnDefinition = "VARCHAR(36)", unique = true)
    @JdbcTypeCode(
        Types.VARCHAR
    )
    private UUID uuid;

    @Enumerated(EnumType.STRING)
    private PlayerRank playerRank;

    @Enumerated(EnumType.STRING)
    @Column(name = "staffRank", nullable = true)
    private StaffRank staffRank;

    @Column(name = "prestigeExpiration", nullable = true)
    private LocalDateTime prestige;

    /**
     * Constructeur sans argument requis par JPA.
     */
    public PlayerRankInfoEntity() {
    }

    public PlayerRankInfoEntity(UUID uuid) {
        this(uuid, PlayerRank.APPRENTI, null, null);
    }

    public PlayerRankInfoEntity(UUID uuid, PlayerRank playerRank, StaffRank staffRank, LocalDateTime prestige) {
        this.uuid = uuid;
        this.playerRank = playerRank;
        this.staffRank = staffRank;
        this.prestige = prestige;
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

    public LocalDateTime getPrestige() {
        return prestige;
    }

    public void setPrestige(LocalDateTime prestige) {
        this.prestige = prestige;
    }

    public PlayerRankInfo toDomain() {
        return new PlayerRankInfo(uuid, playerRank, staffRank, prestige);
    }

    public static PlayerRankInfoEntity toEntity(PlayerRankInfo info) {
        return new PlayerRankInfoEntity(info.getUuid(), info.getPlayerRank(), info.getStaffRank(), info.getPrestigeRank());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PlayerRankInfoEntity)) return false;
        PlayerRankInfoEntity that = (PlayerRankInfoEntity) o;
        return Objects.equals(uuid, that.uuid)
                && playerRank == that.playerRank
                && staffRank == that.staffRank
                && Objects.equals(prestige, that.prestige);
    }

    @Override
    public int hashCode() {
        int result = uuid == null ? 0 : uuid.hashCode();
        result = result * 31 + (playerRank == null ? 0 : playerRank.hashCode());
        result = result * 31 + (staffRank == null ? 0 : staffRank.hashCode());
        result = result * 31 + (prestige == null ? 0 : prestige.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "PlayerRankInfoEntity(uuid=" + uuid + ", playerRank=" + playerRank + ", staffRank=" + staffRank
                + ", prestige=" + prestige + ")";
    }
}
