package onl.tesseract.creative.controller.menu;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.lib.itembuilder.ItemBuilder;
import onl.tesseract.lib.itembuilder.ItemLoreBuilder;
import onl.tesseract.lib.menu.Menu;
import onl.tesseract.lib.menu.MenuSize;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;

public final class PluginsToolsMenu extends Menu {

    public PluginsToolsMenu() {
        this(null);
    }

    public PluginsToolsMenu(Menu previous) {
        super(MenuSize.Three,
            Component.text("Outils/Plugins du serveur", NamedTextColor.DARK_PURPLE, TextDecoration.BOLD),
            previous);
    }

    @Override
    public void placeButtons(Player viewer) {
        fill(
            new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ")
                .build());
        for (int slot : Arrays.asList(1, 4, 7, 9, 12, 14, 17, 20, 24)) {
            addButton(
                slot,
                new ItemBuilder(Material.BLUE_STAINED_GLASS_PANE).name(" ", NamedTextColor.WHITE)
                    .build(), event -> {});
        }

        addButton(12, createFreePluginsItem(), event ->
            new FreePluginsMenu(this).open(viewer));
        addButton(14, createPaidPluginsItem(), event ->
            new PaidPluginsMenu(this).open(viewer));

        addBackButton();
        addCloseButton();
    }

    private ItemStack createFreePluginsItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Découvrez tous les plugins et outils gratuits disponibles sur le serveur.", NamedTextColor.GRAY);

        return new ItemBuilder(Material.BOOKSHELF)
            .name("Plugins gratuits", NamedTextColor.GREEN, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createPaidPluginsItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Découvrez les plugins et outils payants pour aller encore plus loin dans vos constructions.", NamedTextColor.GRAY);

        return new ItemBuilder(Material.GOLD_INGOT)
            .name("Plugins payants", NamedTextColor.GOLD, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }
}
