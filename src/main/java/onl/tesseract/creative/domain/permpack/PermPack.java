package onl.tesseract.creative.domain.permpack;

public enum PermPack {
    ARCEON("arceon"),
    PLAYER_PARTICLES("playerparticules"),
    META_BRUSH("metabrush"),
    DISPLAY_ENTITIES("displayentities"),
    EZEDIT("ezedit");

    private final String groupPerm;

    PermPack(String groupPerm) {
        this.groupPerm = groupPerm;
    }

    public String getGroupPerm() {
        return groupPerm;
    }
}
