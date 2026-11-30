package onl.tesseract.creative.controller.command.staff;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.commandBuilder.annotation.Argument;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.creative.controller.command.argument.PlayerRankCommandArg;
import onl.tesseract.creative.controller.command.argument.StaffRankCommandArg;
import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.domain.rank.StaffRank;
import onl.tesseract.creative.service.rank.PlayerRankService;
import onl.tesseract.lib.command.argument.PlayerArg;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import static onl.tesseract.lib.util.ComponentExtensionsKt.append;

@Command(name = "rank")
@org.springframework.stereotype.Component
public class RankCommand {

    private final PlayerRankService rankService;

    public RankCommand(PlayerRankService rankService) {
        this.rankService = rankService;
    }

    @Command
    public void setStaff(
        @Argument(value = "player", clazz = PlayerArg.class) Player player,
        @Argument(value = "staffRank", clazz = StaffRankCommandArg.class) StaffRank rank,
        CommandSender sender
    ) {
        rankService.setStaffRank(player.getUniqueId(), rank);

        sender.sendMessage(Component.text("Rang mis à jour.", NamedTextColor.YELLOW));
        Component message = Component.text("Votre rang a été mis à jour : ", NamedTextColor.YELLOW);
        message = append(message, rank.name(), rank.getColor(), TextDecoration.BOLD);
        message = append(message, ".", NamedTextColor.YELLOW);
        player.sendMessage(message);
    }

    @Command
    public void resetStaff(
        @Argument(value = "player", clazz = PlayerArg.class) Player player,
        CommandSender sender
    ) {
        rankService.setStaffRank(player.getUniqueId(), null);

        sender.sendMessage(Component.text("Rang réinitialisé.", NamedTextColor.YELLOW));
        player.sendMessage(Component.text("Votre rang a été réinitialisé en membre.", NamedTextColor.YELLOW));
    }

    @Command
    public void setPlayer(
        @Argument(value = "player", clazz = PlayerArg.class) Player player,
        @Argument(value = "playerRank", clazz = PlayerRankCommandArg.class) PlayerRank rank,
        CommandSender sender
    ) {
        rankService.setPlayerRank(player.getUniqueId(), rank);

        sender.sendMessage(Component.text("Rang mis à jour.", NamedTextColor.YELLOW));
        Component message = Component.text("Votre rang a été mis à jour : ", NamedTextColor.YELLOW);
        message = append(message, rank.name(), rank.getColor(), TextDecoration.BOLD);
        message = append(message, ".", NamedTextColor.YELLOW);
        player.sendMessage(message);
    }
}
