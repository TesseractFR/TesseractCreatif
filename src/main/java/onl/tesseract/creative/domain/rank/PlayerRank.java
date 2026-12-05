package onl.tesseract.creative.domain.rank;

import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import onl.tesseract.core.title.Title;
import onl.tesseract.core.title.TitleService;
import onl.tesseract.creative.domain.plot.RankPlot;
import onl.tesseract.creative.util.HeadConstante;
import onl.tesseract.lib.itembuilder.CustomHeadItemBuilder;
import onl.tesseract.lib.service.ServiceContainer;

public enum PlayerRank implements Rank {
    APPRENTI(
        "default",
        TitleServiceHolder.SERV.getById("APPRENTI"),
        NamedTextColor.GREEN,
        HeadConstante.teteApprenti,
        RankPlot.APPRENTI_PLOT,
        0),
    CONCEPTEUR(
        "concepteur",
        TitleServiceHolder.SERV.getById("CONCEPTEUR"),
        NamedTextColor.LIGHT_PURPLE,
        HeadConstante.teteConcepteur,
        RankPlot.CONCEPTEUR_PLOT,
        4),
    CREATEUR(
        "createur",
        TitleServiceHolder.SERV.getById("CREATEUR"),
        NamedTextColor.DARK_PURPLE,
        HeadConstante.teteCreateur,
        RankPlot.CREATEUR_PLOT,
        16),
    INGENIEUR(
        "ingenieur",
        TitleServiceHolder.SERV.getById("INGENIEUR"),
        TextColor.color(0x0064ab),
        HeadConstante.teteIngenieur,
        RankPlot.INGENIEUR_PLOT,
        48),
    BATISSEUR(
        "batisseur",
        TitleServiceHolder.SERV.getById("BATISSEUR"),
        NamedTextColor.BLUE,
        HeadConstante.teteBatisseur,
        RankPlot.BATISSEUR_PLOT,
        168),
    VIRTUOSE(
        "virtuose",
        TitleServiceHolder.SERV.getById("VIRTUOSE"),
        NamedTextColor.AQUA,
        HeadConstante.teteVirtuose,
        RankPlot.VIRTUOSEUR_PLOT,
        Long.MAX_VALUE);

    private final String permGroup;
    private final Title title;
    private final TextColor color;
    private final CustomHeadItemBuilder headBuilder;
    private final RankPlot rankPlot;
    private final long hoursRequired;

    PlayerRank(String permGroup,
               Title title,
               TextColor color,
               CustomHeadItemBuilder headBuilder,
               RankPlot rankPlot,
               long hoursRequired) {
        this.permGroup = permGroup;
        this.title = title;
        this.color = color;
        this.headBuilder = headBuilder;
        this.rankPlot = rankPlot;
        this.hoursRequired = hoursRequired;
    }

    @Override
    public String getPermGroup() {
        return permGroup;
    }

    @Override
    public Title getTitle() {
        return title;
    }

    @Override
    public TextColor getColor() {
        return color;
    }

    public CustomHeadItemBuilder getHeadBuilder() {
        return headBuilder;
    }

    public RankPlot getRankPlot() {
        return rankPlot;
    }

    public long getHoursRequired() {
        return hoursRequired;
    }

    /**
     * Le service est résolu une seule fois, au premier chargement de l'enum.
     */
    private static final class TitleServiceHolder {
        private static final TitleService SERV = ServiceContainer.get(TitleService.class);
    }
}
