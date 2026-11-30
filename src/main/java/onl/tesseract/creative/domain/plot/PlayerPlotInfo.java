package onl.tesseract.creative.domain.plot;

import java.util.Objects;
import java.util.UUID;

public final class PlayerPlotInfo {

    private final UUID uuid;
    private int nbPlot100;
    private int nbPlot250;
    private int nbPlot500;
    private int nbPlot1000;

    public PlayerPlotInfo(UUID uuid) {
        this(uuid, 0, 0, 0, 0);
    }

    public PlayerPlotInfo(UUID uuid, int nbPlot100, int nbPlot250, int nbPlot500, int nbPlot1000) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PlayerPlotInfo other)) return false;
        return Objects.equals(uuid, other.uuid)
                && nbPlot100 == other.nbPlot100
                && nbPlot250 == other.nbPlot250
                && nbPlot500 == other.nbPlot500
                && nbPlot1000 == other.nbPlot1000;
    }

    @Override
    public int hashCode() {
        int result = uuid.hashCode();
        result = result * 31 + Integer.hashCode(nbPlot100);
        result = result * 31 + Integer.hashCode(nbPlot250);
        result = result * 31 + Integer.hashCode(nbPlot500);
        result = result * 31 + Integer.hashCode(nbPlot1000);
        return result;
    }

    @Override
    public String toString() {
        return "PlayerPlotInfo(uuid=" + uuid
                + ", nbPlot100=" + nbPlot100
                + ", nbPlot250=" + nbPlot250
                + ", nbPlot500=" + nbPlot500
                + ", nbPlot1000=" + nbPlot1000 + ")";
    }
}
