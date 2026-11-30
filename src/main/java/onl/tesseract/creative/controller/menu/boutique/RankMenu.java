package onl.tesseract.creative.controller.menu.boutique;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.service.player.PermissionService;
import onl.tesseract.creative.service.rank.PlayerRankService;
import onl.tesseract.lib.menu.CustomHeadItemBuilder;
import onl.tesseract.lib.menu.ItemBuilder;
import onl.tesseract.lib.menu.Menu;
import onl.tesseract.lib.menu.MenuSize;
import onl.tesseract.lib.profile.PlayerProfileService;
import onl.tesseract.lib.service.ServiceContainer;
import onl.tesseract.lib.util.ChatFormats;
import onl.tesseract.lib.util.ItemLoreBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.Locale;

import static net.kyori.adventure.text.format.NamedTextColor.DARK_GRAY;
import static net.kyori.adventure.text.format.NamedTextColor.GOLD;
import static net.kyori.adventure.text.format.NamedTextColor.GRAY;
import static net.kyori.adventure.text.format.NamedTextColor.GREEN;
import static net.kyori.adventure.text.format.NamedTextColor.YELLOW;
import static onl.tesseract.creative.util.BeanProvider.permissionService;
import static onl.tesseract.creative.util.BeanProvider.playerRankService;
import static onl.tesseract.lib.util.ComponentExtensionsKt.append;

public final class RankMenu extends BoutiqueCoreMenu {

    public static final CustomHeadItemBuilder teteInformation = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTY0MzlkMmUzMDZiMjI1NTE2YWE5YTZkMDA3YTdlNzVlZGQyZDUwMTVkMTEzYjQyZjQ0YmU2MmE1MTdlNTc0ZiJ9fX0=",
        ""
    );

    private final PlayerRankService playerRankService = playerRankService();
    private final PermissionService permissionService = permissionService();

    public RankMenu(Player player) {
        this(player, null);
    }

    public RankMenu(Player player, Menu previous) {
        super(
            MenuSize.Three,
            Component.text("Améliorez votre grade", NamedTextColor.BLUE, TextDecoration.BOLD),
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
        BoutiqueRank actualRank = BoutiqueRank.fromPlayerRank(playerRankService.getPlayerRank(getPlayer().getUniqueId()));
        addButton(0, teteInformation
            .name("Informations", NamedTextColor.AQUA, TextDecoration.BOLD)
            .lore()
            .newline()
            .append("Les prix sont dégressifs selon votre grade actuel.", GRAY, TextDecoration.ITALIC)
            .newline()
            .newline()
            .append("Prix à payer = ", GOLD, EnumSet.of(TextDecoration.BOLD, TextDecoration.ITALIC))
            .append("prix du grade cible ", YELLOW, TextDecoration.ITALIC)
            .append("- ", GRAY, TextDecoration.ITALIC)
            .append("prix de votre grade actuel", YELLOW, TextDecoration.ITALIC)
            .newline()
            .newline()
            .append("Virtuose ", NamedTextColor.AQUA, EnumSet.of(TextDecoration.ITALIC, TextDecoration.BOLD))
            .append(": 2500 lys d'or pour tous les grades, puis 1500 à partir de ", GRAY, TextDecoration.ITALIC)
            .append("Bâtisseur", NamedTextColor.BLUE, EnumSet.of(TextDecoration.ITALIC, TextDecoration.BOLD))
            .append(".", GRAY, TextDecoration.ITALIC)
            .newline()
            .buildLore()
            .build(ServiceContainer.get(PlayerProfileService.class)),
            event -> {});
        createRankButton(10, BoutiqueRank.CONCEPTEUR, actualRank);
        createRankButton(12, BoutiqueRank.CREATEUR, actualRank);
        createRankButton(14, BoutiqueRank.INGENIEUR, actualRank);
        createRankButton(16, BoutiqueRank.BATISSEUR, actualRank);
        createRankButton(4, BoutiqueRank.VIRTUOSE, actualRank);

        addBackButton();
        addCloseButton();
    }

    private void createRankButton(int index, BoutiqueRank targetRank, BoutiqueRank actualRank) {
        Player player = getPlayer();
        if (targetRank.compareTo(actualRank) > 0) {
            addButton(index, createRankItem(targetRank, actualRank, true), event -> {
                int price = getPrice(targetRank, actualRank);
                confirmBuyLysDor(player, price, "Confirmer l'achat du grade " + targetRank.getStrName() + " pour " + price + " lys d'or",
                    paid -> {
                        playerRankService.setPlayerRank(
                            player.getUniqueId(),
                            targetRank.getPlayerRank());
                        player.sendMessage(
                            append(ChatFormats.SHOP_ADMIN,
                                "Vous venez d'acheter le grade " + targetRank.getStrName(),
                                GOLD));
                        permissionService.updatePermission(player.getUniqueId());
                        this.close();
                    });
            });
        } else {
            addButton(index, createRankItem(targetRank, actualRank, false), event -> {
            });
        }
    }


    private ItemStack createRankItem(BoutiqueRank targetRank, BoutiqueRank actualRank, boolean buyable) {
        PlayerRank playerRank = targetRank.getPlayerRank();
        ItemLoreBuilder ilb = new ItemLoreBuilder()
                .newline()
                .append("Nombre de plots maximum : ", GRAY, TextDecoration.ITALIC)
                .newline()
                .append("Monde 100 : ", GOLD)
                .append(String.valueOf(playerRank.getRankPlot().getPlot100()), NamedTextColor.WHITE, TextDecoration.BOLD)
                .newline()
                .append("Monde 250 : ", GOLD)
                .append(String.valueOf(playerRank.getRankPlot().getPlot250()), NamedTextColor.WHITE, TextDecoration.BOLD)
                .newline()
                .append("Monde 500 : ", GOLD)
                .append(String.valueOf(playerRank.getRankPlot().getPlot500()), NamedTextColor.WHITE, TextDecoration.BOLD)
                .newline()
                .append("Monde 1000 : ", GOLD)
                .append(String.valueOf(playerRank.getRankPlot().getPlot1000()), NamedTextColor.WHITE, TextDecoration.BOLD)
                .newline();
        if (targetRank == BoutiqueRank.BATISSEUR) {
            ilb = ilb.newline()
                    .append("Obtention de ", GREEN, TextDecoration.BOLD)
                    .append("VoxelSniper", NamedTextColor.DARK_AQUA, TextDecoration.BOLD)
                    .newline();
        }
        if (buyable) {
            int price = getPrice(targetRank, actualRank);
            // Équivalent de entries.filter { it < targetRank }.maxByOrNull { it.price } (premier maximum retenu)
            BoutiqueRank previousRank = null;
            for (BoutiqueRank it : BoutiqueRank.values()) {
                if (it.compareTo(targetRank) < 0 && (previousRank == null || it.getPrice() > previousRank.getPrice())) {
                    previousRank = it;
                }
            }

            ilb = ilb.newline()
                .append("Prix : ", GRAY)
                .newline()
                .append(price + " ", YELLOW, EnumSet.of(TextDecoration.BOLD, TextDecoration.ITALIC))
                .append("lys d'or", YELLOW, TextDecoration.ITALIC);
            if (targetRank != BoutiqueRank.VIRTUOSE) {
                ilb = ilb.newline()
                    .append("(" + targetRank.getHourPrice() + " lys d'or/heure de jeu)", DARK_GRAY, TextDecoration.ITALIC);
            }
            if (previousRank != null && previousRank.getHourPrice() > targetRank.getHourPrice()) {
                ilb = ilb.newline()
                    .append("⭐ Plus rentable que ", GREEN, TextDecoration.ITALIC)
                    .append(previousRank.getStrName(), GREEN, EnumSet.of(TextDecoration.ITALIC, TextDecoration.BOLD));
            }

            ilb = ilb.newline()
                .newline()
                .append("--- Clic gauche ---", NamedTextColor.LIGHT_PURPLE)
                .newline()
                .append("Acheter en lys d'or", NamedTextColor.AQUA)
                .newline();
        } else {
            ilb = ilb.newline()
                    .append("Vous possédez déjà ce grade ", GRAY)
                    .newline();
        }
        return playerRank.getHeadBuilder()
                .name(
                    capitalizeFirstChar(playerRank.name().toLowerCase(Locale.ROOT)), playerRank.getColor(), TextDecoration.BOLD)
                .lore(ilb.get())
                .build(ServiceContainer.get(PlayerProfileService.class));
    }

    /** Équivalent de {@code replaceFirstChar { it.uppercase() }} de Kotlin. */
    private static String capitalizeFirstChar(String value) {
        if (value.isEmpty()) {
            return value;
        }
        return String.valueOf(value.charAt(0)).toUpperCase(Locale.ROOT) + value.substring(1);
    }

    private int getPrice(BoutiqueRank targetRank, BoutiqueRank actualRank) {
        int price = targetRank.getPrice() - actualRank.getPrice();
        return switch (targetRank) {
            case VIRTUOSE -> Math.min(price, 2400);
            default -> price;
        };
    }
}
