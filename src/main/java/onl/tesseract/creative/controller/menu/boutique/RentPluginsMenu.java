package onl.tesseract.creative.controller.menu.boutique;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.creative.service.permpack.PlayerPermPackService;
import onl.tesseract.creative.service.player.PermissionService;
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
import java.time.ZoneId;
import java.time.ZonedDateTime;

import static net.kyori.adventure.text.format.NamedTextColor.AQUA;
import static net.kyori.adventure.text.format.NamedTextColor.DARK_BLUE;
import static net.kyori.adventure.text.format.NamedTextColor.DARK_GREEN;
import static net.kyori.adventure.text.format.NamedTextColor.GOLD;
import static net.kyori.adventure.text.format.NamedTextColor.GRAY;
import static net.kyori.adventure.text.format.NamedTextColor.GREEN;
import static net.kyori.adventure.text.format.NamedTextColor.LIGHT_PURPLE;
import static onl.tesseract.creative.util.BeanProvider.permPackService;
import static onl.tesseract.creative.util.BeanProvider.permissionService;
import static onl.tesseract.lib.util.ComponentExtensionsKt.append;

public final class RentPluginsMenu extends BoutiqueCoreMenu {

    // Note : la tête "tetePlayerParticles" de la version Kotlin n'était jamais utilisée
    // (ni même initialisée, car seules des constantes inlinées du fichier étaient référencées) ; elle n'a pas été reprise.

    private static final String PRIX_TEXT = "Prix : ";

    private static final String PRIX_VALEUR_TEXT = "200 lys d'or / mois";

    private final PlayerPermPackService permPackService = permPackService();
    private final PermissionService permissionService = permissionService();

    public RentPluginsMenu(Player player, Menu previous) {
        super(
            MenuSize.Three,
            Component.text("Louer des plugins et outils", DARK_GREEN, TextDecoration.BOLD),
            previous, player
        );
    }

    @Override
    public void placeButtons(Player viewer) {
        Player player = getPlayer();
        fill(
            new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ")
                    .build());


        addButton(
            4, getArceonItemStack(),
            event -> confirmBuyLysDor(player, 200, "Confirmer l'achat d'un mois d'Arceon pour 200 lys d'or",
                paid -> {
                    permPackService.addTimeLeftArceon(player.getUniqueId(), Duration.ofDays(30));
                    player.sendMessage(append(ChatFormats.SHOP_ADMIN, "Vous venez d'acheter les permissions Arceon", GOLD));
                    permissionService.updatePermission(player.getUniqueId());
                    this.close();
                })
        );

        addButton(
            11, getEzeditItemStack(),
            event -> confirmBuyLysDor(player, 200, "Confirmer l'achat d'un mois de Ezedits pour 200 lys d'or",
                paid -> {
                    permPackService.addTimeLeftEzedit(player.getUniqueId(), Duration.ofDays(30));
                    player.sendMessage(append(ChatFormats.SHOP_ADMIN, "Vous venez d'acheter les permissions Ezedits", GOLD));
                    permissionService.updatePermission(player.getUniqueId());
                    this.close();
                })
        );

        addButton(
            15, getMetaBrushItemStack(),
            event -> confirmBuyLysDor(player, 200, "Confirmer l'achat d'un mois de MetaBrush pour 200 lys d'or",
                paid -> {
                    permPackService.addTimeLeftMetaBrush(player.getUniqueId(), Duration.ofDays(30));
                    player.sendMessage(append(ChatFormats.SHOP_ADMIN, "Vous venez d'acheter les permissions MetaBrush", GOLD));
                    permissionService.updatePermission(player.getUniqueId());
                    this.close();
                })
        );



        addBackButton();
        addCloseButton();
    }

    private ItemStack getArceonItemStack() {
        ItemLoreBuilder ilb = new ItemLoreBuilder().newline()
            .append("Offre l'accès au plugin Arceon", LIGHT_PURPLE)
            .newline()
                .append(PRIX_TEXT, GRAY)
            .newline()
                .append(PRIX_VALEUR_TEXT, GOLD, TextDecoration.ITALIC);
        Duration timeLeft = permPackService.getTimeLeftArceon(getPlayer().getUniqueId());
        addExpirationDate(timeLeft, ilb);
        return new ItemBuilder(Material.PAPER)
                .name("Arceon", GREEN, TextDecoration.BOLD)
                .lore(ilb.get())
                .build();
    }

    private ItemStack getMetaBrushItemStack() {
        ItemLoreBuilder ilb = new ItemLoreBuilder().newline()
                .append("Offre l'accès au plugin MetaBrush", LIGHT_PURPLE)
                .newline()
                .append(PRIX_TEXT, GRAY)
                .newline()
                .append(PRIX_VALEUR_TEXT, GOLD, TextDecoration.ITALIC);
        Duration timeLeft = permPackService.getTimeLeftMetaBrush(getPlayer().getUniqueId());

        addExpirationDate(timeLeft, ilb);
        return new ItemBuilder(Material.BRUSH)
                .name("MetaBrush", DARK_BLUE, TextDecoration.BOLD)
                .lore(ilb.get())
                .build();
    }

    private ItemStack getEzeditItemStack() {
        ItemLoreBuilder ilb = new ItemLoreBuilder().newline()
                .append("Offre l'accès au plugin Ezedits", LIGHT_PURPLE)
                .newline()
                .append(PRIX_TEXT, GRAY)
                .newline()
                .append(PRIX_VALEUR_TEXT, GOLD, TextDecoration.ITALIC);
        Duration timeLeft = permPackService.getTimeLeftEzedit(getPlayer().getUniqueId());

        addExpirationDate(timeLeft, ilb);
        return new ItemBuilder(Material.CLOCK)
                .name("Ezedits", LIGHT_PURPLE, TextDecoration.BOLD)
                .lore(ilb.get())
                .build();
    }

    private void addExpirationDate(Duration timeLeft, ItemLoreBuilder ilb) {
        if (timeLeft.isPositive()) {
            ZonedDateTime expirationDate = Instant.now()
                    .plus(timeLeft)
                    .atZone(ZoneId.systemDefault());
            ilb.newline()
                    .append("Possédé jusqu'au ", LIGHT_PURPLE)
                    .append(
                        expirationDate.getDayOfMonth() + "/" + expirationDate.getMonthValue() + "/" + expirationDate.getYear(),
                        AQUA);
        }
    }

}
