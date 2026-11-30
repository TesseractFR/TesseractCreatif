package onl.tesseract.creative.domain.timeplayed;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import onl.tesseract.creative.util.entityConverter.DurationConverter;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.time.Duration;
import java.util.UUID;

@Table(name = "t_player_time_played")
@Entity
public class PlayerTimePlayedInfo {

    @Id
    @Column(updatable = false, nullable = false, columnDefinition = "VARCHAR(36)", unique = true)
    @JdbcTypeCode(
        Types.VARCHAR
    )
    private UUID uuid;

    @Column(nullable = false)
    @Convert(converter = DurationConverter.class)
    private Duration timePlayed;


    @Column(nullable = false)
    @Convert(converter = DurationConverter.class)
    private Duration timeBougth;

    @Column(nullable = false)
    private int temporalLys;

    @Convert(converter = DurationConverter.class)
    private Duration nextMoneyDuration;

    /**
     * Constructeur sans argument (valeurs par défaut identiques à la version Kotlin), requis par JPA.
     */
    public PlayerTimePlayedInfo() {
        this(UUID.randomUUID(), Duration.ZERO, Duration.ZERO, 0, Duration.ofMinutes(5));
    }

    public PlayerTimePlayedInfo(UUID uuid) {
        this(uuid, Duration.ZERO, Duration.ZERO, 0, Duration.ofMinutes(5));
    }

    public PlayerTimePlayedInfo(UUID uuid, Duration timePlayed, Duration timeBougth, int temporalLys,
                                Duration nextMoneyDuration) {
        this.uuid = uuid;
        this.timePlayed = timePlayed;
        this.timeBougth = timeBougth;
        this.temporalLys = temporalLys;
        this.nextMoneyDuration = nextMoneyDuration;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public Duration getTimePlayed() {
        return timePlayed;
    }

    public void setTimePlayed(Duration timePlayed) {
        this.timePlayed = timePlayed;
    }

    public Duration getTimeBougth() {
        return timeBougth;
    }

    public void setTimeBougth(Duration timeBougth) {
        this.timeBougth = timeBougth;
    }

    public int getTemporalLys() {
        return temporalLys;
    }

    public void setTemporalLys(int temporalLys) {
        this.temporalLys = temporalLys;
    }

    public Duration getNextMoneyDuration() {
        return nextMoneyDuration;
    }

    public void setNextMoneyDuration(Duration nextMoneyDuration) {
        this.nextMoneyDuration = nextMoneyDuration;
    }
}
