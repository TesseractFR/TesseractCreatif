package onl.tesseract.creative.controller.menu;

import kotlin.Unit;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.core.vote.AVoteRewardMenu;
import onl.tesseract.creative.service.timeplayed.PlayerTimePlayedService;
import onl.tesseract.lib.chat.ChatFormats;
import onl.tesseract.lib.itembuilder.ItemBuilder;
import onl.tesseract.lib.menu.Menu;
import onl.tesseract.lib.menu.MenuSize;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.EnumSet;
import java.util.UUID;

import static onl.tesseract.creative.util.BeanProvider.playerTimePlayedService;
import static onl.tesseract.lib.util.ComponentExtensionsKt.plus;

public final class CreativeVoteRewardMenu extends AVoteRewardMenu {

    private final PlayerTimePlayedService playerTimePlayedService = playerTimePlayedService();

    public CreativeVoteRewardMenu(UUID uuid, Menu menu) {
        super(uuid, MenuSize.Two, menu);
    }

    @Override
    public void placeButtons(Player viewer) {
        fill(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE, " ").build());
        addBackButton();
        addCloseButton();

        addConvertionRewardButton(4, viewer);
    }

    public void addConvertionRewardButton(int index, Player viewer) {
        addButton(
            index, new ItemBuilder(Material.CLOCK)
                    .name("Lys temporels", NamedTextColor.GOLD, TextDecoration.BOLD)
                    .lore()
                    .newline()
                    .append("Échanger des points de vote contre des lys temporels, permettant notamment d'acheter des ", NamedTextColor.GRAY, TextDecoration.ITALIC)
                .append("plots supplémentaires", NamedTextColor.WHITE, EnumSet.of(TextDecoration.BOLD, TextDecoration.ITALIC))
                .append(".", NamedTextColor.GRAY, TextDecoration.ITALIC)
                .newline(2)
                    .append("1 point", NamedTextColor.YELLOW)
                    .append(" = ", NamedTextColor.GRAY)
                    .append("1 lys temporel", NamedTextColor.YELLOW)
                    .buildLore()
                    .build(),
            event -> askAmount(viewer, amount -> {
                playerTimePlayedService.addTemporalLys(getPlayerID(), amount);
                Player player = Bukkit.getPlayer(getPlayerID());
                if (player != null) {
                    player.sendMessage(plus(ChatFormats.VOTE, "Vous avez reçu " + amount + " lys temporels !"));
                }
                return Unit.INSTANCE;
            })
        );


    }
}
