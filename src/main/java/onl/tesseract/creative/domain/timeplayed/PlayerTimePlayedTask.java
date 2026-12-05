package onl.tesseract.creative.domain.timeplayed;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.core.afk.AfkManager;
import onl.tesseract.core.persistence.hibernate.boutique.TPlayerInfoService;
import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.service.rank.PlayerRankService;
import onl.tesseract.creative.service.timeplayed.PlayerTimePlayedService;
import onl.tesseract.lib.gender.Gender;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import static onl.tesseract.lib.util.ComponentExtensionsKt.append;

/**
 * Task to update the player's time played, and auto-rank.
 */
@org.springframework.stereotype.Component
public class PlayerTimePlayedTask {

    private static final long PERIOD = 1L;
    private static final long TIME_TEMPORAL_LYS = 5L;

    private final AfkManager afkManager;
    private final PlayerTimePlayedService playerTimePlayedService;
    private final PlayerRankService playerRankService;
    private final TPlayerInfoService tplayerInfoService;

    public PlayerTimePlayedTask(AfkManager afkManager,
                                PlayerTimePlayedService playerTimePlayedService,
                                PlayerRankService playerRankService,
                                TPlayerInfoService tplayerInfoService) {
        this.afkManager = afkManager;
        this.playerTimePlayedService = playerTimePlayedService;
        this.playerRankService = playerRankService;
        this.tplayerInfoService = tplayerInfoService;
    }

    @Scheduled(fixedRate = PERIOD, timeUnit = TimeUnit.SECONDS, scheduler = "bukkitScheduler")
    public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (!afkManager.isAfk(player)) {
                playerTimePlayedService.addPlayerTimePlayed(player.getUniqueId(), PERIOD);
                checkUpdateRank(player);
                checkUpdateTimeMoney(player);
            }
        }
    }

    private void checkUpdateTimeMoney(Player player) {
        PlayerRank playerRank = playerRankService.getPlayerRank(player.getUniqueId());
        if (playerRank.compareTo(PlayerRank.BATISSEUR) < 0) {
            return;
        }
        Duration nextDuration = playerTimePlayedService.getNextMoneyDuration(player.getUniqueId());
        nextDuration = nextDuration.minusSeconds(PERIOD);
        if (!nextDuration.isPositive()) {
            nextDuration = Duration.ofMinutes(TIME_TEMPORAL_LYS);
            playerTimePlayedService.incrementTemporalLys(player.getUniqueId(), playerRankService.isPrestige(player.getUniqueId()));
        }
        playerTimePlayedService.setNextMoneyDuration(player.getUniqueId(), nextDuration);
    }

    private void checkUpdateRank(Player player) {
        UUID uuid = player.getUniqueId();
        PlayerRank playerRank = playerRankService.getPlayerRank(uuid);
        if (playerRank.compareTo(PlayerRank.BATISSEUR) < 0) {
            PlayerRank nextRank = playerRankService.getNextPlayerRank(uuid);
            Duration timeForRankUp = playerTimePlayedService.getTimeBeforeRankUp(uuid, nextRank);
            if (!timeForRankUp.isPositive()) {
                playerRankService.setPlayerRank(uuid, nextRank);
                Component rankUpMessage = getRankUpMessage(player, nextRank);
                Bukkit.broadcast(rankUpMessage);
            }
        }
    }

    private Component getRankUpMessage(Player player, PlayerRank nextRank) {
        Gender gender = tplayerInfoService.get(player.getUniqueId()).getGenre();
        Component rankUpMessage = Component.text("---------------------------------------------", NamedTextColor.GOLD);
        rankUpMessage = append(rankUpMessage, "\nFélicitations à ", NamedTextColor.GOLD);
        rankUpMessage = append(rankUpMessage, player.getName(), NamedTextColor.RED, TextDecoration.BOLD);
        rankUpMessage = append(rankUpMessage, " qui vient d'obtenir le grade ", NamedTextColor.GOLD);
        rankUpMessage = append(rankUpMessage, nextRank.getTitle().getDisplayName(gender), nextRank.getColor(), TextDecoration.BOLD);
        rankUpMessage = append(rankUpMessage, " !", NamedTextColor.GOLD);
        rankUpMessage = append(rankUpMessage, "\n---------------------------------------------", NamedTextColor.GOLD);
        return rankUpMessage;
    }
}
