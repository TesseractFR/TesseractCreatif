package onl.tesseract.creative.domain.scoreBoard;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import onl.tesseract.creative.service.timeplayed.PlayerTimePlayedService;
import onl.tesseract.creative.util.DurationFormat;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import java.time.Duration;

public class PlayerTimeMoneyBoard extends Board {

    private final PlayerTimePlayedService timePlayedService;

    public PlayerTimeMoneyBoard(Player player, PlayerTimePlayedService timePlayedService) {
        super(player);
        this.timePlayedService = timePlayedService;
    }

    private void createCurrentWorld() {
        createDynamicLine(0, Component.empty(), Component.text(getPlayer().getWorld().getName(), NamedTextColor.YELLOW));
        createStaticLine(1, "" + ChatColor.GOLD + ChatColor.ITALIC + ChatColor.BOLD + "- Monde actuel -");
    }

    private void createTimePlayed() {
        createDynamicLine(8, Component.empty(), Component.text(getTimePlayedFormatted(), NamedTextColor.YELLOW));
        createStaticLine(9, "" + ChatColor.GOLD + ChatColor.ITALIC + ChatColor.BOLD + "- Temps de jeu -");
    }

    private void createLysTemporel() {
        createDynamicLine(
            3,
            Component.text("Prochain : ", NamedTextColor.YELLOW),
            Component.text(getRemainingTimeFormatted(), NamedTextColor.YELLOW));
        createStaticLine(4, "    ");
        createDynamicLine(
            5,
            Component.text("Possédés : ", NamedTextColor.YELLOW),
            Component.text(getTemporalLys(), NamedTextColor.YELLOW));
        createStaticLine(6, "" + ChatColor.GOLD + ChatColor.ITALIC + ChatColor.BOLD + "- Lys temporels -");
    }

    private int getTemporalLys() {
        return timePlayedService.getTemporalLys(getPlayer().getUniqueId());
    }

    private String getRemainingTimeFormatted() {
        Duration nextTemporalLys = timePlayedService.getNextMoneyDuration(getPlayer().getUniqueId());
        String remainingTimeFormatted = DurationFormat.formatTime(nextTemporalLys);
        return remainingTimeFormatted;
    }

    private String getTimePlayedFormatted() {
        Duration timePlayed = timePlayedService.getPlayerTimePlayed(getPlayer().getUniqueId());
        String timePlayedFormatted = DurationFormat.formatTime(timePlayed);
        return timePlayedFormatted;
    }

    @Override
    public void setup() {
        createCurrentWorld();
        createStaticLine(2, " ");
        createLysTemporel();
        createStaticLine(7, "  ");
        createTimePlayed();
        createStaticLine(10, "   ");


    }

    @Override
    public void update() {
        updateLine(0, null, Component.text(getPlayer().getWorld().getName(), NamedTextColor.YELLOW));
        updateLine(3, null, Component.text(getRemainingTimeFormatted(), NamedTextColor.YELLOW));
        updateLine(5, null, Component.text(getTemporalLys(), NamedTextColor.YELLOW));
        updateLine(8, null, Component.text(getTimePlayedFormatted(), NamedTextColor.YELLOW));
    }
}
