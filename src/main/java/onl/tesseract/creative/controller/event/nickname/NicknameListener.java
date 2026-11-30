package onl.tesseract.creative.controller.event.nickname;

import onl.tesseract.core.event.ColoredChat;
import onl.tesseract.creative.service.nickname.NicknameService;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.springframework.stereotype.Component;

@Component
public class NicknameListener implements Listener {

    private final NicknameService nicknameService;

    public NicknameListener(NicknameService nicknameService) {
        this.nicknameService = nicknameService;
    }

    public NicknameService getNicknameService() {
        return nicknameService;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        String nickname = nicknameService.getNickname(event.getPlayer().getUniqueId());

        if (nickname != null) {
            net.kyori.adventure.text.Component formattedNickname = ColoredChat.colorComponent(net.kyori.adventure.text.Component.text(nickname));
            event.getPlayer().displayName(formattedNickname);
            event.getPlayer().playerListName(formattedNickname);
        }
    }
}
