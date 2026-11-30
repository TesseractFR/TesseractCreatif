package onl.tesseract.creative.service.chat;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.TextComponent.Builder;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.domain.rank.StaffRank;
import onl.tesseract.creative.service.rank.PlayerRankService;
import onl.tesseract.creative.service.timeplayed.PlayerTimePlayedService;
import onl.tesseract.creative.util.DurationFormat;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;

@Service
public class PlayerTagHoverService {

    private final PlayerRankService rankService;
    private final PlayerTimePlayedService timePlayedService;

    public PlayerTagHoverService(PlayerRankService rankService, PlayerTimePlayedService timePlayedService) {
        this.rankService = rankService;
        this.timePlayedService = timePlayedService;
    }

    public Component getHoverComponent(UUID uuid) {
        OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(uuid);
        PlayerRank playerRank = rankService.getPlayerRank(uuid);
        StaffRank staffRank = rankService.getStaffRank(uuid);
        Duration timePlayed = timePlayedService.getPlayerTimePlayed(uuid);
        String formattedTime = DurationFormat.formatTime(timePlayed);

        Builder hoverText = Component.text();
        if (rankService.isPrestige(uuid)) {
            hoverText.append(Component.text("✦ ", NamedTextColor.YELLOW));
            hoverText.append(Component.text("PRESTIGE", NamedTextColor.GOLD, TextDecoration.BOLD));
            hoverText.append(Component.text(" ✦", NamedTextColor.YELLOW));
            hoverText.appendNewline();
        }

        String name = offlinePlayer.getName();
        hoverText.append(Component.text("Pseudo : ", NamedTextColor.GOLD))
            .append(Component.text(name != null ? name : "Inconnu", NamedTextColor.WHITE)) // ✅ Pseudo en blanc
            .append(Component.newline());

        if (staffRank != null) {
            hoverText.append(Component.text("Grade Staff : ", NamedTextColor.GOLD))
                .append(Component.text(staffRank.name(), staffRank.getColor()))
                .append(Component.newline());
        }
        hoverText.append(Component.text("Grade Joueur : ", NamedTextColor.GOLD))
            .append(Component.text(playerRank.name(), playerRank.getColor()))
            .append(Component.newline())
            .append(Component.text("Temps de jeu : ", NamedTextColor.GOLD))
            .append(Component.text(formattedTime, NamedTextColor.WHITE))
            .append(Component.newline())
            .append(Component.text("Cliquez pour envoyer un message.", NamedTextColor.GRAY, TextDecoration.ITALIC));

        return hoverText.build();
    }

    public TextComponent getOnClickComponent(UUID uuid) {
        return getOnClickComponent(uuid, null);
    }

    public TextComponent getOnClickComponent(UUID uuid, Component displayComponent) {
        OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(uuid);
        TextColor color;
        if (rankService.isPrestige(uuid)) {
            color = NamedTextColor.GOLD;
        } else {
            StaffRank staffRank = rankService.getStaffRank(uuid);
            TextColor staffColor = staffRank != null ? staffRank.getColor() : null;
            color = staffColor != null ? staffColor : rankService.getPlayerRank(uuid).getColor();
        }
        String name = offlinePlayer.getName();
        String playerName = name != null ? name : "Inconnu";

        TextComponent finalComponent = (TextComponent) (displayComponent != null ? displayComponent : Component.text(playerName, color));

        TextComponent textComponent = finalComponent
            .hoverEvent(HoverEvent.showText((ComponentLike) () -> getHoverComponent(uuid)))
            .clickEvent(ClickEvent.suggestCommand("/msg " + playerName + " "));

        return textComponent;
    }
}
