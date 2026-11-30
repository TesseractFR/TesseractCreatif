package onl.tesseract.creative.domain.plot;

public enum RankPlot {
    APPRENTI_PLOT(1, 1, 0, 0),
    CONCEPTEUR_PLOT(2, 2, 0, 0),
    CREATEUR_PLOT(3, 3, 1, 0),
    INGENIEUR_PLOT(4, 4, 2, 0),
    BATISSEUR_PLOT(5, 5, 3, 1),
    VIRTUOSEUR_PLOT(6, 6, 4, 2);

    private final int plot100;
    private final int plot250;
    private final int plot500;
    private final int plot1000;

    RankPlot(int plot100, int plot250, int plot500, int plot1000) {
        this.plot100 = plot100;
        this.plot250 = plot250;
        this.plot500 = plot500;
        this.plot1000 = plot1000;
    }

    public int getPlot100() {
        return plot100;
    }

    public int getPlot250() {
        return plot250;
    }

    public int getPlot500() {
        return plot500;
    }

    public int getPlot1000() {
        return plot1000;
    }
}
