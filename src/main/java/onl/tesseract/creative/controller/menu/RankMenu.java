package onl.tesseract.creative.controller.menu;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.creative.controller.menu.boutique.CreativeBoutiqueMenu;
import onl.tesseract.creative.controller.menu.boutique.PrestigeMenu;
import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.lib.menu.ItemBuilder;
import onl.tesseract.lib.menu.Menu;
import onl.tesseract.lib.menu.MenuSize;
import onl.tesseract.lib.profile.PlayerProfileService;
import onl.tesseract.lib.service.ServiceContainer;
import onl.tesseract.lib.util.ItemLoreBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.EnumSet;

import static net.kyori.adventure.text.format.NamedTextColor.BLUE;
import static net.kyori.adventure.text.format.NamedTextColor.GOLD;
import static onl.tesseract.creative.util.HeadConstante.teteApprenti;
import static onl.tesseract.creative.util.HeadConstante.teteBatisseur;
import static onl.tesseract.creative.util.HeadConstante.teteConcepteur;
import static onl.tesseract.creative.util.HeadConstante.teteCreateur;
import static onl.tesseract.creative.util.HeadConstante.teteIngenieur;
import static onl.tesseract.creative.util.HeadConstante.teteVirtuose;


public final class RankMenu extends Menu {

    public RankMenu() {
        this(null);
    }

    public RankMenu(Menu previous) {
        super(MenuSize.Three, Component.text("Grades", NamedTextColor.DARK_GREEN, TextDecoration.BOLD), previous);
    }

    @Override
    public void placeButtons(Player viewer) {
        fill(
            new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ")
                    .build());
        for (int slot : Arrays.asList(12, 14, 20, 22, 24)) {
            addButton(
                slot,
                new ItemBuilder(Material.MAGENTA_STAINED_GLASS_PANE).name(" ", NamedTextColor.WHITE)
                    .build(), event -> {});
        }
        addButton(0, createApprentiItem(), event -> {});
        addButton(2, createConcepteurItem(), event -> {});
        addButton(4, createCreateurItem(), event -> {});
        addButton(6, createIngenieurItem(), event -> {});
        addButton(8, createBatisseurItem(), event -> {});
        addButton(21, createVirtuoseItem(), event ->
            new CreativeBoutiqueMenu(viewer, this).open(viewer));
        addButton(23, createPrestigeItem(), event ->
            new PrestigeMenu(viewer, this).open(viewer));

        addBackButton();
        addCloseButton();
    }

    private ItemStack createApprentiItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Grade initial !", NamedTextColor.RED, TextDecoration.BOLD)
            .newline().newline()
            .append("Nombre de plots maximum : ", NamedTextColor.GRAY, TextDecoration.ITALIC)
            .newline()
            .append("Monde 100 : ", GOLD).append("1", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Monde 250 : ", GOLD).append("1", NamedTextColor.WHITE, TextDecoration.BOLD);
        return teteApprenti
            .name(PlayerRank.APPRENTI.name(), PlayerRank.APPRENTI.getColor(), TextDecoration.BOLD)
            .lore(ilb.get())
            .build(ServiceContainer.get(PlayerProfileService.class));
    }

    private ItemStack createConcepteurItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Obtenable après : ", NamedTextColor.GRAY, TextDecoration.ITALIC)
            .append("4h de jeu", NamedTextColor.RED, TextDecoration.BOLD)
            .newline().newline()
            .append("Nombre de plots maximum : ", NamedTextColor.GRAY, TextDecoration.ITALIC)
            .newline()
            .append("Monde 100 : ", GOLD).append("2", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Monde 250 : ", GOLD).append("2", NamedTextColor.WHITE, TextDecoration.BOLD);
        return teteConcepteur
            .name(PlayerRank.CONCEPTEUR.name(), PlayerRank.CONCEPTEUR.getColor(), TextDecoration.BOLD)
            .lore(ilb.get())
            .build(ServiceContainer.get(PlayerProfileService.class));
    }

    private ItemStack createCreateurItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Obtenable après : ", NamedTextColor.GRAY, TextDecoration.ITALIC)
            .append("16h de jeu", NamedTextColor.RED, TextDecoration.BOLD)
            .newline().newline()
            .append("Nombre de plots maximum : ", NamedTextColor.GRAY, TextDecoration.ITALIC)
            .newline()
            .append("Monde 100 : ", GOLD).append("3", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Monde 250 : ", GOLD).append("3", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Monde 500 : ", GOLD).append("1", NamedTextColor.WHITE, TextDecoration.BOLD);
        return teteCreateur
            .name(PlayerRank.CREATEUR.name(), PlayerRank.CREATEUR.getColor(), TextDecoration.BOLD)
            .lore(ilb.get())
            .build(ServiceContainer.get(PlayerProfileService.class));
    }

    private ItemStack createIngenieurItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Obtenable après : ", NamedTextColor.GRAY, TextDecoration.ITALIC)
            .append("2j de jeu", NamedTextColor.RED, TextDecoration.BOLD)
            .newline().newline()
            .append("Nombre de plots maximum : ", NamedTextColor.GRAY, TextDecoration.ITALIC)
            .newline()
            .append("Monde 100 : ", GOLD).append("4", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Monde 250 : ", GOLD).append("4", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Monde 500 : ", GOLD).append("2", NamedTextColor.WHITE, TextDecoration.BOLD);
        return teteIngenieur
            .name(PlayerRank.INGENIEUR.name(), PlayerRank.INGENIEUR.getColor(), TextDecoration.BOLD)
            .lore(ilb.get())
            .build(ServiceContainer.get(PlayerProfileService.class));
    }

    private ItemStack createBatisseurItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Obtenable après : ", NamedTextColor.GRAY, TextDecoration.ITALIC)
            .append("7j de jeu", NamedTextColor.RED, TextDecoration.BOLD)
            .newline().newline()
            .append("Nombre de plots maximum : ", NamedTextColor.GRAY, TextDecoration.ITALIC)
            .newline()
            .append("Monde 100 : ", GOLD).append("5", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Monde 250 : ", GOLD).append("5", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Monde 500 : ", GOLD).append("3", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Monde 1000 : ", GOLD).append("1", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline().newline()
            .append("Obtention de ", NamedTextColor.GREEN, TextDecoration.BOLD).append("VoxelSniper", NamedTextColor.DARK_AQUA, TextDecoration.BOLD);
        return teteBatisseur
            .name(PlayerRank.BATISSEUR.name(), PlayerRank.BATISSEUR.getColor(), TextDecoration.BOLD)
            .lore(ilb.get())
            .build(ServiceContainer.get(PlayerProfileService.class));
    }


    private ItemStack createVirtuoseItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Grade PAYANT !", NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD)
            .newline()
            .append(" (Clique pour ouvrir la boutique)", NamedTextColor.DARK_PURPLE, TextDecoration.ITALIC)
            .newline().newline()
            .append("Nombre de plots maximum :", NamedTextColor.GRAY, TextDecoration.ITALIC)
            .newline()
            .append("Monde 100 : ", GOLD).append("6", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Monde 200 : ", GOLD).append("6", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Monde 500 : ", GOLD).append("4", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Monde 1000 : ", GOLD).append("2", NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline().newline()
            .append("Avantages supplémentaires : ", NamedTextColor.GREEN, TextDecoration.BOLD)
            .newline()
            .append("- Grade ", GOLD, TextDecoration.ITALIC)
            .append("Bâtisseur", BLUE, EnumSet.of(TextDecoration.ITALIC, TextDecoration.BOLD))
            .newline()
            .append("- Obtention de ", GOLD, TextDecoration.ITALIC)
            .append("Arceon", NamedTextColor.DARK_AQUA, EnumSet.of(TextDecoration.ITALIC, TextDecoration.BOLD))
            .newline()
            .append("- Commande ", GOLD)
            .append("/nick", NamedTextColor.WHITE, EnumSet.of(TextDecoration.ITALIC, TextDecoration.BOLD))
            .newline()
            .append("- Et bien plus encore...", GOLD, TextDecoration.ITALIC);
        return teteVirtuose
            .name(PlayerRank.VIRTUOSE.name(), PlayerRank.VIRTUOSE.getColor(), TextDecoration.BOLD)
            .lore(ilb.get())
            .build(ServiceContainer.get(PlayerProfileService.class));
    }

    private ItemStack createPrestigeItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Grade PAYANT (temporaire)", NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD)
            .newline()
            .append(" (Clique pour ouvrir la boutique)", NamedTextColor.DARK_PURPLE, TextDecoration.ITALIC)
            .newline().newline()
            .append("/!\\ ", NamedTextColor.DARK_GREEN, EnumSet.of(TextDecoration.ITALIC,TextDecoration.BOLD))
            .append("Ce grade vous ajoute des plugins mais ne remplace pas votre grade actuel.", NamedTextColor.DARK_GREEN, TextDecoration.ITALIC)
            .newline()
            .append("Il est complémentaire et n'inclut pas les avantages des autres grades (contrairement à Virtuose).", NamedTextColor.GRAY, TextDecoration.ITALIC)
            .newline().newline()
            .append("Plugins supplémentaires : ", NamedTextColor.GREEN)
            .newline()
            .append("- ", NamedTextColor.GRAY)
            .append("Metabrush", NamedTextColor.RED, TextDecoration.BOLD)
            .newline()
            .append("- ", NamedTextColor.GRAY)
            .append("EzEdits", GOLD, TextDecoration.BOLD);
        return new ItemBuilder(Material.NETHER_STAR)
            .name("PRESTIGE", GOLD, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

}

