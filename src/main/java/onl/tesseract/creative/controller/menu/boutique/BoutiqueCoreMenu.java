package onl.tesseract.creative.controller.menu.boutique;

import kotlin.Unit;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.core.boutique.BoutiqueService;
import onl.tesseract.creative.service.timeplayed.PlayerTimePlayedService;
import onl.tesseract.lib.menu.ItemBuilder;
import onl.tesseract.lib.menu.Menu;
import onl.tesseract.lib.menu.MenuService;
import onl.tesseract.lib.menu.MenuSize;
import onl.tesseract.lib.profile.PlayerProfileService;
import onl.tesseract.lib.util.ChatFormats;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.EnumSet;
import java.util.UUID;
import java.util.function.Consumer;

import static net.kyori.adventure.text.format.NamedTextColor.BLUE;
import static net.kyori.adventure.text.format.NamedTextColor.DARK_AQUA;
import static net.kyori.adventure.text.format.NamedTextColor.GOLD;
import static net.kyori.adventure.text.format.NamedTextColor.GRAY;
import static net.kyori.adventure.text.format.NamedTextColor.YELLOW;
import static onl.tesseract.lib.util.ComponentExtensionsKt.append;

public abstract class BoutiqueCoreMenu extends Menu {

    private final Player player;

    private final PlayerProfileService playerProfileService = onl.tesseract.creative.util.BeanProvider.playerProfileService();
    private final BoutiqueService boutiqueService = onl.tesseract.creative.util.BeanProvider.boutiqueService();
    private final PlayerTimePlayedService playerTimePlayedService = onl.tesseract.creative.util.BeanProvider.playerTimePlayedService();
    private final MenuService menuService = onl.tesseract.creative.util.BeanProvider.menuService();

    public BoutiqueCoreMenu(MenuSize size, Component name, Menu previous, Player player) {
        super(size, name, previous);
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    protected PlayerProfileService getPlayerProfileService() {
        return playerProfileService;
    }

    protected BoutiqueService getBoutiqueService() {
        return boutiqueService;
    }

    protected PlayerTimePlayedService getPlayerTimePlayedService() {
        return playerTimePlayedService;
    }

    protected MenuService getMenuService() {
        return menuService;
    }

    @Override
    public void placeButtons(Player viewer) {
        fill(
            new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ")
                    .build());
        addBoutiqueButton(player, getSize().getSize() - 5);
    }

    public void addBoutiqueButton(Player player, int slot) {
        UUID uuid = player.getUniqueId();
        int temporalLys = playerTimePlayedService.getTemporalLys(uuid);
        addButton(
            slot, new ItemBuilder(Material.RAW_GOLD)
                .name("Monnaies", GOLD, TextDecoration.BOLD)
                .lore()
                .newline()
                .append("Vous avez ", GRAY)
                .append(String.valueOf(getMarketCurrency(uuid)), DARK_AQUA, TextDecoration.BOLD)
                .append(" lys d'or.", GRAY)
                .newline()
                .append("Vous avez ", GRAY)
                .append(String.valueOf(temporalLys), DARK_AQUA, TextDecoration.BOLD)
                .append(" lys temporel(s).", GRAY)
                .newline()
                .newline()
                .append("Lys temporel : ", YELLOW, TextDecoration.ITALIC)
                .append("Monnaie gagnée toutes les ", GRAY, TextDecoration.ITALIC)
                .append("5min ", GRAY, EnumSet.of(TextDecoration.ITALIC, TextDecoration.BOLD))
                .append("de jeu à partir du grade ", GRAY, TextDecoration.ITALIC)
                .append("Bâtisseur", BLUE, EnumSet.of(TextDecoration.BOLD, TextDecoration.ITALIC))
                .append(" ou en ", GRAY, TextDecoration.ITALIC)
                .append("votant", GRAY, EnumSet.of(TextDecoration.BOLD, TextDecoration.ITALIC))
                .append(".", GRAY, TextDecoration.ITALIC)
                .newline()
                .buildLore()
                .build(),
            event -> player.sendMessage(
                append(append(Component.text("[", GOLD),
                    "Cliquez ici pour acheter des lys d'or", YELLOW),
                    "]", GOLD)
                    .clickEvent(
                        ClickEvent.openUrl("https://tesseract.craftingstore.net/")
                    )
            )
        );
    }

    public void confirmBuyLysDor(Player player, int price, String message, Consumer<Integer> consumer) {
        confirmBuyLysDor(player, price, Component.text(message), consumer);
    }

    public void confirmBuyLysDor(Player player, int price, Component message, Consumer<Integer> consumer) {
        if (getMarketCurrency(player.getUniqueId()) < price) {
            player.sendMessage(append(ChatFormats.SHOP_ADMIN, "Vous n'avez pas suffisamment de lys d'or. Nécessite : " + price));
            return;
        }
        menuService.openConfirmationMenu(
            player, message, this, () -> {
                withdrawMarketCurrency(player.getUniqueId(), price);
                consumer.accept(price);
                return Unit.INSTANCE;
            });
    }

    protected int getMarketCurrency(UUID uuid) {
        return boutiqueService.getPlayerBoutiqueInfo(uuid).getMarketCurrency();
    }

    protected void withdrawMarketCurrency(UUID uuid, int amount) {
        if (!(amount > 0)) {
            throw new IllegalArgumentException("Amount must be greater than zero!");
        }
        if (!(getMarketCurrency(uuid) > amount)) {
            throw new IllegalArgumentException("Player don't have enough MarketCurrency!");
        }
        boutiqueService.addMarketCurrency(uuid, -amount);
    }

    protected void confirmBuyLysTemporel(Player player, int price, Component message, Consumer<Integer> consumer) {
        if (getTemporalLys(player.getUniqueId()) < price) {
            player.sendMessage(append(ChatFormats.SHOP_ADMIN, "Vous n'avez pas suffisamment de lys temporels. Nécessite : " + price));
            return;
        }
        menuService.openConfirmationMenu(
            player, message, this, () -> {
                withdrawLysTemporel(player.getUniqueId(), price);
                consumer.accept(price);
                return Unit.INSTANCE;
            });
    }

    private int getTemporalLys(UUID uniqueId) {
        return playerTimePlayedService.getTemporalLys(uniqueId);
    }

    private int getShopPoint(UUID uniqueId) {
        return boutiqueService.getPlayerBoutiqueInfo(uniqueId).getShopPoints();
    }

    private void withdrawLysTemporel(UUID uniqueId, int price) {
        playerTimePlayedService.addTemporalLys(uniqueId, -price);
    }
}
