package onl.tesseract.creative.domain.scoreBoard;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import onl.tesseract.core.persistence.hibernate.boutique.TPlayerInfoService;
import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.service.rank.PlayerRankService;
import onl.tesseract.creative.service.timeplayed.PlayerTimePlayedService;
import onl.tesseract.creative.util.DurationFormat;
import onl.tesseract.lib.gender.Gender;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import java.time.Duration;
import java.util.Locale;

public class PlayerRankBoard extends Board {

    private final PlayerRankService playerRankService;
    private final PlayerTimePlayedService playerTimePlayedService;
    private final TPlayerInfoService tplayerInfoService;

    public PlayerRankBoard(Player player,
                           PlayerRankService playerRankService,
                           PlayerTimePlayedService playerTimePlayedService,
                           TPlayerInfoService tplayerInfoService) {
        super(player);
        this.playerRankService = playerRankService;
        this.playerTimePlayedService = playerTimePlayedService;
        this.tplayerInfoService = tplayerInfoService;
    }

    private void createTimeNextRank() {
        if (getActualRank().ordinal() < PlayerRank.BATISSEUR.ordinal()) {

            createDynamicLine(
                3, Component.empty(),
                Component.text(getNextRankTime(), NamedTextColor.YELLOW));
            createDynamicLine(
                4, Component.empty(),
                getNextRankName());
            createStaticLine(5, "" + ChatColor.GOLD + ChatColor.ITALIC + ChatColor.BOLD + "- Grade suivant -");
        }
    }

    private Component getNextRankName() {
        PlayerRank nextRank = getNextRank();
        Gender nextRankGender = tplayerInfoService.get(getPlayer().getUniqueId()).getGenre();
        return Component.text(
            nextRank.getTitle().getDisplayName(nextRankGender)
                    .toUpperCase(Locale.ROOT), nextRank.getColor());
    }

    private String getNextRankTime() {
        PlayerRank nextRank = getNextRank();
        Duration remainingTime = playerTimePlayedService.getTimeBeforeRankUp(getPlayer().getUniqueId(), nextRank);
        String remainingTimeFormatted = DurationFormat.formatTime(remainingTime);
        return remainingTimeFormatted;
    }

    private PlayerRank getNextRank() {
        return playerRankService.getNextPlayerRank(getPlayer().getUniqueId());
    }

    private Component getActualRankName() {
        PlayerRank rank = getActualRank();
        Gender currentGender = tplayerInfoService.get(getPlayer().getUniqueId()).getGenre();
        return Component.text(
            rank.getTitle().getDisplayName(currentGender)
                    .toUpperCase(Locale.ROOT), rank.getColor());
    }

    private void createTimePlayed() {
        createDynamicLine(10, Component.empty(), Component.text(getTimePlayedFormatted(), NamedTextColor.YELLOW));
        createStaticLine(11, "" + ChatColor.GOLD + ChatColor.ITALIC + ChatColor.BOLD + "- Temps de jeu -");
    }

    private String getTimePlayedFormatted() {
        Duration timePlayed = playerTimePlayedService.getPlayerTimePlayed(getPlayer().getUniqueId());
        String timePlayedFormatted = DurationFormat.formatTime(timePlayed);
        return timePlayedFormatted;
    }

    private void createActualRank() {
        createDynamicLine(
            7, Component.empty(),
            getActualRankName());
        createStaticLine(8, "" + ChatColor.GOLD + ChatColor.ITALIC + ChatColor.BOLD + "- Grade actuel -");
    }

    private void createCurrentWorld() {
        createDynamicLine(0, Component.empty(), Component.text(getPlayer().getWorld().getName(), NamedTextColor.YELLOW));
        createStaticLine(1, "" + ChatColor.GOLD + ChatColor.ITALIC + ChatColor.BOLD + "- Monde actuel -");
    }

    private PlayerRank getActualRank() {
        return playerRankService.getPlayerRank(getPlayer().getUniqueId());
    }

    @Override
    public void setup() {
        createCurrentWorld();
        createStaticLine(2, " ");
        createTimeNextRank();
        createStaticLine(6, "  ");
        createActualRank();
        createStaticLine(9, "   ");
        createTimePlayed();
    }

    @Override
    public void update() {
        updateLine(0, null, Component.text(getPlayer().getWorld().getName(), NamedTextColor.YELLOW));
        updateLine(3, null, Component.text(getNextRankTime(), NamedTextColor.YELLOW));
        updateLine(4, null, getNextRankName());
        updateLine(7, null, getActualRankName());
        updateLine(10, null, Component.text(getTimePlayedFormatted(), NamedTextColor.YELLOW));
    }
}
