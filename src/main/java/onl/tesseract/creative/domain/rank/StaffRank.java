package onl.tesseract.creative.domain.rank;

import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import onl.tesseract.core.title.Title;
import onl.tesseract.core.title.TitleService;
import onl.tesseract.lib.service.ServiceContainer;

import java.util.Objects;

public enum StaffRank implements Rank {
    GUIDE("guide", TitleServiceHolder.SERV.getById("GUIDE"), NamedTextColor.YELLOW),
    BUILDER(
        "builder", TitleServiceHolder.SERV.getById("BUILDER"),
        Objects.requireNonNull(TextColor.fromHexString("#0088FF"))
    ),
    ARCHITECTE(
        "architecte", TitleServiceHolder.SERV.getById("ARCHITECTE"),
        Objects.requireNonNull(TextColor.fromHexString("#A815FD"))
    ),
    MODERATEUR("moderateur", TitleServiceHolder.SERV.getById("MODERATEUR"), NamedTextColor.GOLD),
    ADMINISTRATEUR("administrateur", TitleServiceHolder.SERV.getById("ADMINISTRATEUR"), NamedTextColor.RED);

    private final String permGroup;
    private final Title title;
    private final TextColor color;

    StaffRank(String permGroup, Title title, TextColor color) {
        this.permGroup = permGroup;
        this.title = title;
        this.color = color;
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

    /**
     * Le service est résolu une seule fois, au premier chargement de l'enum.
     */
    private static final class TitleServiceHolder {
        private static final TitleService SERV = ServiceContainer.get(TitleService.class);
    }
}
