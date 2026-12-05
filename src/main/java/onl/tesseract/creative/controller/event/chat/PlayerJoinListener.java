package onl.tesseract.creative.controller.event.chat;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.core.event.ColoredChat;
import onl.tesseract.creative.domain.rank.StaffRank;
import onl.tesseract.creative.service.nickname.NicknameService;
import onl.tesseract.creative.service.player.PermissionService;
import onl.tesseract.creative.service.rank.PlayerRankService;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.UUID;

import static onl.tesseract.lib.util.ComponentExtensionsKt.append;

@org.springframework.stereotype.Component
public class PlayerJoinListener implements Listener {

    private final NicknameService nicknameService;
    private final PermissionService permissionService;
    private final PlayerRankService rankService;

    public PlayerJoinListener(NicknameService nicknameService,
                              PermissionService permissionService,
                              PlayerRankService rankService) {
        this.nicknameService = nicknameService;
        this.permissionService = permissionService;
        this.rankService = rankService;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Component displayNameComponent = getFormattedDisplayName(event.getPlayer().getUniqueId(), event.getPlayer().getName());
        if (!event.getPlayer().hasPlayedBefore()) {
            event.getPlayer().teleport(onl.tesseract.core.Config.Companion.invoke().getFirstSpawnLocation());
            event.joinMessage(
                append(Component.text("Bienvenue ", NamedTextColor.GOLD)
                        .append(displayNameComponent), " sur le Créatif !", NamedTextColor.GOLD)
            );
        } else {
            event.joinMessage(
                append(Component.text("+ ", NamedTextColor.GREEN)
                        .append(displayNameComponent), " a rejoint le serveur.", NamedTextColor.GOLD)
            );
        }
        permissionService.updatePermission(event.getPlayer().getUniqueId());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Component displayNameComponent = getFormattedDisplayName(event.getPlayer().getUniqueId(), event.getPlayer().getName());
        event.quitMessage(
            append(Component.text("- ", NamedTextColor.RED)
                    .append(displayNameComponent), " s'est déconnecté.", NamedTextColor.GOLD)
        );
    }

    private Component getFormattedDisplayName(UUID uuid, String playerName) {
        String nickname = nicknameService.getNickname(uuid);
        StaffRank staffRank = rankService.getStaffRank(uuid);
        if (nickname != null) {
            Component colored = ColoredChat.colorComponent(Component.text(nickname));
            return colored.color() == null ? colored.color(NamedTextColor.WHITE) : colored;
        } else if (rankService.isPrestige(uuid)) {
            return Component.text("✦ ", NamedTextColor.YELLOW)
                .append(Component.text(playerName, NamedTextColor.GOLD, TextDecoration.BOLD))
                .append(Component.text(" ✦", NamedTextColor.YELLOW));
        } else if (staffRank != null) {
            return Component.text(playerName, staffRank.getColor());
        } else {
            return Component.text(playerName, rankService.getPlayerRank(uuid).getColor());
        }
    }

}
