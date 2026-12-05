package onl.tesseract.creative.domain.chat;

import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.creative.domain.rank.StaffRank;
import onl.tesseract.creative.service.chat.PlayerTagHoverService;
import onl.tesseract.creative.service.rank.PlayerRankService;
import onl.tesseract.lib.chat.tag.PlayerTag;
import onl.tesseract.lib.util.Util;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class CreativePlayerTag implements PlayerTag {

    private final PlayerRankService rankService;
    private final PlayerTagHoverService playerTagHover;

    private final Pattern mentionPattern = Pattern.compile(".* ?((@|j#)(\\S+)).*");

    public CreativePlayerTag(PlayerRankService rankService, PlayerTagHoverService playerTagHover) {
        this.rankService = rankService;
        this.playerTagHover = playerTagHover;
    }

    @Override
    public Matcher getMatcher(TextComponent component) {
        return mentionPattern.matcher(component.content());
    }

    @Override
    public TextComponent apply(TextComponent component, Player sender) {
        Matcher matcher = mentionPattern.matcher(component.content());
        if (matcher.find()) {
            String pseudo = matcher.group(3);
            OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(pseudo);

            if (!offlinePlayer.hasPlayedBefore()) {
                return Util.replace(
                    component,
                    matcher.start(1),
                    matcher.end(1),
                    net.kyori.adventure.text.Component.text(pseudo)
                            .style(component.style()));
            } else {
                Player onlinePlayer = offlinePlayer.getPlayer();
                if (onlinePlayer != null) {
                    onlinePlayer.playSound(
                        Objects.requireNonNull(offlinePlayer.getPlayer()).getLocation(),
                        Sound.ENTITY_EXPERIENCE_ORB_PICKUP,
                        5f,
                        1f);
                }
                return Util.replace(component, matcher.start(1), matcher.end(1), getComponent(offlinePlayer.getUniqueId()));
            }
        } else {
            return component;
        }
    }

    @Override
    public TextComponent hover(UUID obj) {
        return obj != null ? (TextComponent) playerTagHover.getHoverComponent(obj) : null;
    }

    @Override
    public TextComponent getComponent(UUID obj) {
        OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(obj);
        String name = offlinePlayer.getName();
        String playerName = name != null ? name : "Inconnu";

        StaffRank staffRank = rankService.getStaffRank(obj);
        TextColor color = staffRank != null ? staffRank.getColor() : rankService.getPlayerRank(obj).getColor();
        return playerTagHover.getOnClickComponent(
            obj,
            net.kyori.adventure.text.Component.text(playerName, color, TextDecoration.BOLD));
    }


}
