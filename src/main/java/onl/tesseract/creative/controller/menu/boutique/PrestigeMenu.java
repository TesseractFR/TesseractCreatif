package onl.tesseract.creative.controller.menu.boutique;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.lib.menu.ItemBuilder;
import onl.tesseract.lib.menu.Menu;
import onl.tesseract.lib.menu.MenuSize;
import onl.tesseract.lib.util.ChatFormats;
import onl.tesseract.lib.util.ItemLoreBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;

import static net.kyori.adventure.text.format.NamedTextColor.AQUA;
import static net.kyori.adventure.text.format.NamedTextColor.BLUE;
import static net.kyori.adventure.text.format.NamedTextColor.DARK_GRAY;
import static net.kyori.adventure.text.format.NamedTextColor.GOLD;
import static net.kyori.adventure.text.format.NamedTextColor.GRAY;
import static net.kyori.adventure.text.format.NamedTextColor.GREEN;
import static net.kyori.adventure.text.format.NamedTextColor.LIGHT_PURPLE;
import static net.kyori.adventure.text.format.NamedTextColor.RED;
import static net.kyori.adventure.text.format.NamedTextColor.WHITE;
import static net.kyori.adventure.text.format.NamedTextColor.YELLOW;
import static onl.tesseract.creative.util.BeanProvider.playerRankService;
import static onl.tesseract.lib.util.ComponentExtensionsKt.append;

public final class PrestigeMenu extends BoutiqueCoreMenu {

    private static final String BUY_WITH_LYS_MESSAGE = "Acheter en lys d'or";
    private static final String PRICE_MESSAGE = "Prix : ";
    private static final String LEFT_CLICK_MESSAGE = "--- Clic gauche ---";

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public PrestigeMenu(Player player, Menu previous) {
        super(
            MenuSize.Three,
            Component.text("Acheter le grade Prestige", BLUE, TextDecoration.BOLD),
            previous, player
        );
    }

    @Override
    public void placeButtons(Player viewer) {
        Player player = getPlayer();
        fill(
            new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ")
                    .build());

        addButton(0, createPrestigeStatusItem(viewer), event -> {});

        for (int slot : Arrays.asList(1, 4, 7, 9, 12, 14, 17, 20, 24)) {
            addButton(
                slot,
                new ItemBuilder(Material.BLUE_STAINED_GLASS_PANE).name(" ", WHITE)
                    .build(), event -> {});
        }

        ItemStack item1 = new ItemBuilder(Material.NETHER_STAR)
            .name("1 mois Prestige", GOLD, TextDecoration.BOLD)
            .lore(lore(250, 250))
            .build();
        addButton(
            11, item1,
            event -> confirmBuyLysDor(player, 250, "Confirmer l'achat d'un mois de Prestige pour 250 lys d'or",
                paid -> {
                    playerRankService().addPrestige(player.getUniqueId(), 30);
                    player.sendMessage(append(ChatFormats.SHOP_ADMIN, "Vous venez d'acheter un mois de Prestige", GOLD));
                    this.close();
                })
        );
        ItemStack item2 = new ItemBuilder(Material.NETHER_STAR)
            .name("3 mois Prestige", GOLD, TextDecoration.BOLD)
            .lore(lore(675, 225))
            .build();
        addButton(
            13, item2,
            event -> confirmBuyLysDor(player, 225 * 3, "Confirmer l'achat de trois mois de Prestige pour " + (225 * 3) + " lys d'or",
                paid -> {
                    playerRankService().addPrestige(player.getUniqueId(), 30 * 3);
                    player.sendMessage(append(ChatFormats.SHOP_ADMIN, "Vous venez d'acheter trois mois de Prestige", GOLD));
                    this.close();
                })
        );
        ItemStack item3 = new ItemBuilder(Material.NETHER_STAR)
            .name("6 mois Prestige", GOLD, TextDecoration.BOLD)
            .lore(lore(1200, 200, "⭐ Le plus rentable !"))
            .build();
        addButton(
            15, item3,
            event -> confirmBuyLysDor(player, 200 * 6, "Confirmer l'achat de six mois de Prestige pour " + (200 * 6) + " lys d'or",
                paid -> {
                    playerRankService().addPrestige(player.getUniqueId(), 30 * 6);
                    player.sendMessage(append(ChatFormats.SHOP_ADMIN, "Vous venez d'acheter six mois de Prestige", GOLD));
                    this.close();
                })
        );

        addBackButton();
        addCloseButton();
    }

    private List<Component> lore(int totalPrice, int monthlyPrice) {
        return lore(totalPrice, monthlyPrice, null);
    }

    private List<Component> lore(int totalPrice, int monthlyPrice, String bonus) {
        var loreBuilder = new ItemBuilder(Material.STONE).lore()
            .newline()
            .append(PRICE_MESSAGE, GRAY)
            .newline()
            .append(totalPrice + " ", YELLOW, EnumSet.of(TextDecoration.BOLD, TextDecoration.ITALIC))
            .append("lys d'or", YELLOW, TextDecoration.ITALIC)
            .newline()
            .append("(" + monthlyPrice + " lys d'or/mois)", DARK_GRAY, TextDecoration.ITALIC);
        if (bonus != null) {
            loreBuilder.newline().append(bonus, GREEN, TextDecoration.BOLD);
        }
        return loreBuilder
            .newline()
            .newline()
            .append("Plugins inclus :", GRAY)
            .newline()
            .append("- ", GRAY)
            .append("Metabrush", RED, TextDecoration.BOLD)
            .newline()
            .append("- ", GRAY)
            .append("EzEdits", GOLD, TextDecoration.BOLD)
            .newline()
            .newline()
            .append(LEFT_CLICK_MESSAGE, LIGHT_PURPLE)
            .newline()
            .append(BUY_WITH_LYS_MESSAGE, AQUA)
            .get();
    }

    private ItemStack createPrestigeStatusItem(Player viewer) {
        boolean isPrestige = playerRankService().isPrestige(viewer.getUniqueId());
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline();
        if (isPrestige) {
            ilb.append("Vous possédez le grade ", GRAY)
                .append("PRESTIGE", GOLD, TextDecoration.BOLD)
                .append(".", GRAY);
            LocalDateTime expiration = playerRankService().getPrestige(viewer.getUniqueId());
            Duration timeLeft = Duration.between(LocalDateTime.now(), expiration);
            addExpirationDate(timeLeft, ilb);
        } else {
            ilb.append("Vous ne possédez pas le grade ", GRAY)
                .append("Prestige", GOLD, TextDecoration.BOLD)
                .append(".", GRAY);
        }
        return new ItemBuilder(getPlayerProfileService().getPlayerHead(viewer.getUniqueId()))
            .name(viewer.getName(), AQUA, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private void addExpirationDate(Duration timeLeft, ItemLoreBuilder ilb) {
        if (timeLeft.isPositive()) {
            ZonedDateTime expirationDate = Instant.now()
                    .plus(timeLeft)
                    .atZone(ZoneId.systemDefault());
            ilb.newline()
                    .append("Possédé jusqu'au ", GRAY)
                    .append(expirationDate.format(dateFormatter), GREEN, TextDecoration.BOLD);
        }
    }

}
