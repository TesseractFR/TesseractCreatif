package onl.tesseract.creative.domain.plot;

public enum PlotWorld {
    WORLD_100("100"),
    WORLD_250("250"),
    WORLD_500("500"),
    WORLD_1000("1000"),
    WORLD_EVENT("event");

    private final String world;

    PlotWorld(String world) {
        this.world = world;
    }

    public String getWorld() {
        return world;
    }
}
