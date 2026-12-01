package onl.tesseract.creative.controller.menu.boutique;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.service.player.PermissionService;
import onl.tesseract.creative.service.rank.PlayerRankService;
import onl.tesseract.lib.chat.ChatFormats;
import onl.tesseract.lib.itembuilder.CustomHeadItemBuilder;
import onl.tesseract.lib.itembuilder.ItemBuilder;
import onl.tesseract.lib.menu.Menu;
import onl.tesseract.lib.menu.MenuSize;
import onl.tesseract.lib.profile.PlayerProfileService;
import onl.tesseract.lib.service.ServiceContainer;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

import java.util.Arrays;
import java.util.EnumSet;

import static net.kyori.adventure.text.format.NamedTextColor.GOLD;
import static net.kyori.adventure.text.format.NamedTextColor.GRAY;
import static onl.tesseract.creative.controller.menu.boutique.BoutiqueConstante.virtuoseItem;
import static onl.tesseract.creative.util.BeanProvider.permissionService;
import static onl.tesseract.creative.util.BeanProvider.playerRankService;
import static onl.tesseract.lib.util.ComponentExtensionsKt.append;

public final class CreativeBoutiqueMenu extends BoutiqueCoreMenu {

    public static final CustomHeadItemBuilder teteAchatPlots = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTdmODJhY2ViOThmZTA2OWU4YzE2NmNlZDAwMjQyYTc2NjYwYmJlMDcwOTFjOTJjZGRlNTRjNmVkMTBkY2ZmOSJ9fX0=",
        "97f82aceb98fe069e8c166ced00242a76660bbe07091c92cdde54c6ed10dcff9"
    );
    public static final CustomHeadItemBuilder teteRankUp = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjVhODRlNjM5NGJhZjhiZDc5NWZlNzQ3ZWZjNTgyY2RlOTQxNGZjY2YyZjFjODYwOGYxYmUxOGMwZTA3OTEzOCJ9fX0=",
        "65a84e6394baf8bd795fe747efc582cde9414fccf2f1c8608f1be18c0e079138"
    );
    public static final CustomHeadItemBuilder teteVirtuose = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTdiYzI1MWE2Y2IwZDZkOWYwNWM1NzExOTExYTZlYzI0YjIwOWRiZTY0MjY3OTAxYTRiMDM3NjFkZWJjZjczOCJ9fX0=",
        "e7bc251a6cb0d6d9f05c5711911a6ec24b209dbe64267901a4b03761debcf738"
    );

    private final PlayerRankService playerRankService = playerRankService();
    private final PermissionService permissionService = permissionService();

    public CreativeBoutiqueMenu(Player player, Menu previous) {
        super(
            MenuSize.Three,
            Component.text(
                "Boutique du Créatif",
                NamedTextColor.RED, TextDecoration.BOLD),
            previous,
            player);
    }

    @Override
    public void placeButtons(Player viewer) {
        super.placeButtons(viewer);


        for (int slot : Arrays.asList(1, 4, 7, 9, 12, 14, 17, 20, 24)) {
            addButton(
                slot,
                new ItemBuilder(Material.BLUE_STAINED_GLASS_PANE).name(" ", NamedTextColor.WHITE)
                        .build(), event -> {});
        }

        addButton(
            10, teteAchatPlots
                    .name("Achat de plots", GOLD, TextDecoration.BOLD)
                    .lore()
                    .newline()
                    .append("Acquérez des plots supplémentaires avec des lys d'or ou lys temporels !", GRAY, TextDecoration.ITALIC)
                    .buildLore()
                    .build(ServiceContainer.get(PlayerProfileService.class)),
            event -> new PlotMenu(getPlayer(), this).open(viewer)
        );
        addVirtuose();


        addButton(
            12, teteRankUp
                    .name("Améliorez votre grade", NamedTextColor.DARK_PURPLE, TextDecoration.BOLD)
                    .lore()
                    .newline()
                    .append("Accélérez votre progression pour débloquer plus de plots et de fonctionnalités !", GRAY, TextDecoration.ITALIC)
                    .buildLore()
                    .build(ServiceContainer.get(PlayerProfileService.class)),
            event -> new RankMenu(getPlayer(), this).open(viewer)
        );

        addButton(
            16, new ItemBuilder(Material.NETHER_STAR)
                .name("Grade PRESTIGE", GOLD, TextDecoration.BOLD)
                .lore()
                .newline()
                .append("/!\\ ", NamedTextColor.DARK_GREEN, EnumSet.of(TextDecoration.ITALIC, TextDecoration.BOLD))
                .append("Ce grade vous ajoute des plugins mais ne remplace pas votre grade actuel.", NamedTextColor.DARK_GREEN, TextDecoration.ITALIC)
                .newline()
                .append("Il est complémentaire et n'inclut pas les avantages des autres grades (contrairement à Virtuose).", GRAY, TextDecoration.ITALIC)
                .newline().newline()
                .append("Plugins supplémentaires : ", NamedTextColor.GREEN)
                .newline()
                .append("- ", GRAY)
                .append("Metabrush", NamedTextColor.RED, TextDecoration.BOLD)
                .newline()
                .append("- ", GRAY)
                .append("EzEdits", GOLD, TextDecoration.BOLD).buildLore()
                .flags(ItemFlag.HIDE_ATTRIBUTES)
                .build(),
            event -> new PrestigeMenu(getPlayer(), this).open(viewer)
        );

        addBackButton();
        addCloseButton();
    }

    private void addVirtuose() {
        Player player = getPlayer();
        if (playerRankService.getPlayerRank(player.getUniqueId()) == PlayerRank.VIRTUOSE) {
            addButton(
                14, teteVirtuose
                    .name("Grade VIRTUOSE", NamedTextColor.AQUA, TextDecoration.BOLD)
                    .lore()
                    .newline()
                    .append("Déjà possédé", GRAY)
                    .buildLore()
                    .build(ServiceContainer.get(PlayerProfileService.class)), event -> {});
        } else {
            BoutiqueRank actualRank = BoutiqueRank.fromPlayerRank(playerRankService.getPlayerRank(player.getUniqueId()));
            int price = getVirtuosePrice(actualRank);
            addButton(
                14, virtuoseItem(price),
                event -> confirmBuyLysDor(player, price, "Confirmer l'achat du grade Virtuose pour " + price + " lys d'or",
                    paid -> {
                        playerRankService.setPlayerRank(player.getUniqueId(), PlayerRank.VIRTUOSE);
                        player.sendMessage(append(ChatFormats.SHOP_ADMIN, "Vous venez d'acheter le grade Virtuose", GOLD));
                        permissionService.updatePermission(player.getUniqueId());
                        this.close();
                    })
            );
        }

    }

    private int getVirtuosePrice(BoutiqueRank actualRank) {
        int price = BoutiqueRank.VIRTUOSE.getPrice() - actualRank.getPrice();
        return Math.min(price, 2400);
    }
}
