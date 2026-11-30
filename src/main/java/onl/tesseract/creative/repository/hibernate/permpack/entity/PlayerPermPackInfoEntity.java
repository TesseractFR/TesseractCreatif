package onl.tesseract.creative.repository.hibernate.permpack.entity;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import onl.tesseract.creative.domain.permpack.PlayerPermPackInfo;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "t_player_perm_packs")
@Cacheable
@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class PlayerPermPackInfoEntity {

    @Id
    @Column(updatable = false, nullable = false, columnDefinition = "VARCHAR(36)", unique = true)
    @JdbcTypeCode(
        Types.VARCHAR
    )
    private UUID uuid;
    private Instant arceonExpirationDate;
    private Instant metaBrushExpirationDate;
    private Instant ezeditExpirationDate;

    /**
     * Constructeur sans argument requis par JPA.
     */
    public PlayerPermPackInfoEntity() {
    }

    public PlayerPermPackInfoEntity(UUID uuid) {
        this(uuid, null, null, null);
    }

    public PlayerPermPackInfoEntity(UUID uuid,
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

    public PlayerPermPackInfo toDomain() {
        return new PlayerPermPackInfo(uuid, arceonExpirationDate, metaBrushExpirationDate, ezeditExpirationDate);
    }

    public static PlayerPermPackInfoEntity toEntity(PlayerPermPackInfo info) {
        return new PlayerPermPackInfoEntity(info.getUuid(), info.getArceonExpirationDate(),
                info.getMetaBrushExpirationDate(), info.getEzeditExpirationDate());
    }
}
