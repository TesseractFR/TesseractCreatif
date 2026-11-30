package onl.tesseract.creative.repository.hibernate.plot.entity;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import onl.tesseract.creative.domain.plot.PlayerPlotInfo;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.util.UUID;

@Entity
@Table(name = "t_player_plot")
@Cacheable
@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class PlayerPlotInfoEntity {

    @Id
    @Column(updatable = false, nullable = false, columnDefinition = "VARCHAR(36)", unique = true)
    @JdbcTypeCode(
        Types.VARCHAR
    )
    private UUID uuid;

    @Column
    private int nbPlot100;

    @Column
    private int nbPlot250;

    @Column
    private int nbPlot500;

    @Column
    private int nbPlot1000;

    /**
     * Constructeur sans argument (valeurs par défaut identiques à la version Kotlin), requis par JPA.
     */
    public PlayerPlotInfoEntity() {
        this(UUID.randomUUID(), 0, 0, 0, 0);
    }

    public PlayerPlotInfoEntity(UUID uuid, int nbPlot100, int nbPlot250, int nbPlot500, int nbPlot1000) {
        this.uuid = uuid;
        this.nbPlot100 = nbPlot100;
        this.nbPlot250 = nbPlot250;
        this.nbPlot500 = nbPlot500;
        this.nbPlot1000 = nbPlot1000;
    }

    public UUID getUuid() {
        return uuid;
    }

    public int getNbPlot100() {
        return nbPlot100;
    }

    public void setNbPlot100(int nbPlot100) {
        this.nbPlot100 = nbPlot100;
    }

    public int getNbPlot250() {
        return nbPlot250;
    }

    public void setNbPlot250(int nbPlot250) {
        this.nbPlot250 = nbPlot250;
    }

    public int getNbPlot500() {
        return nbPlot500;
    }

    public void setNbPlot500(int nbPlot500) {
        this.nbPlot500 = nbPlot500;
    }

    public int getNbPlot1000() {
        return nbPlot1000;
    }

    public void setNbPlot1000(int nbPlot1000) {
        this.nbPlot1000 = nbPlot1000;
    }

    public PlayerPlotInfo toDomain() {
        return new PlayerPlotInfo(uuid, nbPlot100, nbPlot250, nbPlot500, nbPlot1000);
    }

    public static PlayerPlotInfoEntity toEntity(PlayerPlotInfo info) {
        return new PlayerPlotInfoEntity(info.getUuid(), info.getNbPlot100(), info.getNbPlot250(),
                info.getNbPlot500(), info.getNbPlot1000());
    }
}
