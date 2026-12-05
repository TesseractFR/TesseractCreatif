package onl.tesseract.creative.domain.rank;

import net.kyori.adventure.text.format.TextColor;
import onl.tesseract.core.title.Title;

public interface Rank {
    String getPermGroup();

    Title getTitle();

    TextColor getColor();
}
