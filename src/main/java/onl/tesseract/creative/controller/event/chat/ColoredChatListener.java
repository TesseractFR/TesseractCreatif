package onl.tesseract.creative.controller.event.chat;

import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.core.event.ColoredChat;
import onl.tesseract.core.persistence.hibernate.boutique.TPlayerInfoService;
import onl.tesseract.core.title.Title;
import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.domain.rank.StaffRank;
import onl.tesseract.creative.service.chat.PlayerTagHoverService;
import onl.tesseract.creative.service.nickname.NicknameService;
import onl.tesseract.creative.service.rank.PlayerRankService;
import onl.tesseract.lib.gender.Gender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

@org.springframework.stereotype.Component
public class ColoredChatListener implements Listener {

    private final NicknameService nicknameService;
    private final PlayerRankService rankService;
    private final TPlayerInfoService tPlayerInfoService;
    private final PlayerTagHoverService playerTagHoverService;

    public ColoredChatListener(NicknameService nicknameService,
                               PlayerRankService rankService,
                               TPlayerInfoService tPlayerInfoService,
                               PlayerTagHoverService playerTagHoverService) {
        this.nicknameService = nicknameService;
        this.rankService = rankService;
        this.tPlayerInfoService = tPlayerInfoService;
        this.playerTagHoverService = playerTagHoverService;
    }

    @EventHandler
    public void onPlayerChat(AsyncChatEvent event) {
        Player player = event.getPlayer();
        PlayerRank playerRank = rankService.getPlayerRank(player.getUniqueId());
        StaffRank staffRank = rankService.getStaffRank(player.getUniqueId());
        boolean prestigeRank = rankService.isPrestige(player.getUniqueId());
        TextColor staffColor = staffRank != null ? staffRank.getColor() : null;
        TextColor color = staffColor != null ? staffColor : playerRank.getColor();
        Title staffTitle = staffRank != null ? staffRank.getTitle() : null;
        Title titleDisplay = staffTitle != null ? staffTitle : playerRank.getTitle();

        Gender gender = tPlayerInfoService.get(player.getUniqueId()).getGenre();
        String nickname = nicknameService.getNickname(player.getUniqueId());

        Component displayNameComponent;
        if (nickname != null) {
            Component coloredNickname = ColoredChat.colorComponent(Component.text(nickname));
            displayNameComponent = playerTagHoverService.getOnClickComponent(player.getUniqueId(), coloredNickname);
        } else {
            displayNameComponent = playerTagHoverService.getOnClickComponent(player.getUniqueId());
        }


        Component prefix;
        if (prestigeRank) {
            prefix = Component.text()
                    .append(Component.text("[Prestige] ", NamedTextColor.GOLD, TextDecoration.BOLD))
                    .append(displayNameComponent)
                    .append(Component.text(" : ", NamedTextColor.WHITE))
                    .build();
        } else {
            prefix = Component.text()
                    .append(Component.text("[" + titleDisplay.getDisplayName(gender) + "] ", color, TextDecoration.BOLD))
                    .append(displayNameComponent)
                    .append(Component.text(" : ", NamedTextColor.WHITE))
                    .build();
        }

        event.renderer((source, sourceDisplayName, message, viewer) ->
            Component.text()
                .append(prefix)
                .append(event.message())
                .build()
        );
    }
}
