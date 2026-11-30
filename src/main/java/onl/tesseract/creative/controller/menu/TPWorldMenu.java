package onl.tesseract.creative.controller.menu;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.creative.domain.plot.PlotWorld;
import onl.tesseract.creative.service.world.WorldService;
import onl.tesseract.lib.menu.ItemBuilder;
import onl.tesseract.lib.menu.Menu;
import onl.tesseract.lib.menu.MenuSize;
import onl.tesseract.lib.profile.PlayerProfileService;
import onl.tesseract.lib.service.ServiceContainer;
import onl.tesseract.lib.util.ItemLoreBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import static onl.tesseract.creative.util.HeadConstante.tete100;
import static onl.tesseract.creative.util.HeadConstante.tete1000;
import static onl.tesseract.creative.util.HeadConstante.tete250;
import static onl.tesseract.creative.util.HeadConstante.tete500;
import static onl.tesseract.creative.util.HeadConstante.teteEvent;

public final class TPWorldMenu extends Menu {

    private final WorldService worldService;

    public TPWorldMenu(WorldService worldService) {
        this(worldService, null);
    }

    public TPWorldMenu(WorldService worldService, Menu previous) {
        super(
            MenuSize.Three,
            Component.text("Menu des téléportations", NamedTextColor.BLUE, TextDecoration.BOLD),
            previous);
        this.worldService = worldService;
    }

    @Override
    public void placeButtons(Player viewer) {
        fill(
            new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name("")
                    .build());

        addButton(
            0, createWorld100Item(), event ->
            teleport(viewer, PlotWorld.WORLD_100));

        addButton(
            11, createWorld250Item(), event ->
            teleport(viewer, PlotWorld.WORLD_250));

        addButton(
            4, createWorld500Item(), event ->
            teleport(viewer, PlotWorld.WORLD_500));

        addButton(
            15, createWorld1000Item(), event ->
            teleport(viewer, PlotWorld.WORLD_1000));

        addButton(8, createEventWorldItem(), event ->
            teleport(viewer, PlotWorld.WORLD_EVENT));

        addBackButton();
        addCloseButton();
    }

    private void teleport(Player viewer, PlotWorld plotWorld) {
        viewer.teleport(worldService.getWorldSpawn(plotWorld));
    }

    private ItemStack createWorld100Item() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Cliquez pour vous téléporter dans le monde 100x100.", NamedTextColor.GRAY);
        return tete100
            .name("Monde 100x100", NamedTextColor.AQUA, TextDecoration.BOLD)
            .lore(ilb.get())
            .build(ServiceContainer.get(PlayerProfileService.class));
    }

    private ItemStack createWorld250Item() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Cliquez pour vous téléporter dans le monde 250x250.", NamedTextColor.GRAY);
        return tete250
            .name("Monde 250x250", NamedTextColor.YELLOW, TextDecoration.BOLD)
            .lore(ilb.get())
            .build(ServiceContainer.get(PlayerProfileService.class));
    }

    private ItemStack createWorld500Item() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Cliquez pour vous téléporter dans le monde 500x500.", NamedTextColor.GRAY);
        return tete500
            .name("Monde 500x500", NamedTextColor.GOLD, TextDecoration.BOLD)
            .lore(ilb.get())
            .build(ServiceContainer.get(PlayerProfileService.class));
    }

    private ItemStack createWorld1000Item() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Cliquez pour vous téléporter dans le monde 1000x1000.", NamedTextColor.GRAY);
        return tete1000
            .name("Monde 1000x1000", NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD)
            .lore(ilb.get())
            .build(ServiceContainer.get(PlayerProfileService.class));
    }

    private ItemStack createEventWorldItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Cliquez pour vous téléporter dans le monde Event.", NamedTextColor.GRAY);
        return teteEvent
            .name("Monde Event", NamedTextColor.RED, TextDecoration.BOLD)
            .lore(ilb.get())
            .build(ServiceContainer.get(PlayerProfileService.class));
    }

}

