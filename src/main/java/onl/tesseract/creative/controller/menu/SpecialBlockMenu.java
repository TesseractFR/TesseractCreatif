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

public final class SpecialBlockMenu extends Menu {

    private final Player player;

    public SpecialBlockMenu(Player player) {
        this(player, null);
    }

    public SpecialBlockMenu(Player player, Menu previous) {
        super(
            MenuSize.Three,
            Component.text("Blocs spéciaux", NamedTextColor.DARK_AQUA, TextDecoration.BOLD),
            previous);
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    @Override
    public void placeButtons(Player viewer) {
        fill(
            new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name("")
                    .build());

        addButton(0, createCommandBlockItem(), event ->
            player.getInventory().addItem(new ItemStack(Material.COMMAND_BLOCK)));

        addButton(10, createChainCommandBlockItem(), event ->
            player.getInventory().addItem(new ItemStack(Material.CHAIN_COMMAND_BLOCK)));

        addButton(2, createRepeatingCommandBlockItem(), event ->
            player.getInventory().addItem(new ItemStack(Material.REPEATING_COMMAND_BLOCK)));

        addButton(12, createCommandBlockMinecartItem(), event ->
            player.getInventory().addItem(new ItemStack(Material.COMMAND_BLOCK_MINECART)));

        addButton(4, createStructureBlockItem(), event ->
            player.getInventory().addItem(new ItemStack(Material.STRUCTURE_BLOCK)));

        addButton(14, createJigsawBlockItem(), event ->
            player.getInventory().addItem(new ItemStack(Material.JIGSAW)));

        addButton(6, createStructureVoidItem(), event ->
            player.getInventory().addItem(new ItemStack(Material.STRUCTURE_VOID)));

        addButton(16, createBarrierItem(), event ->
            player.getInventory().addItem(new ItemStack(Material.BARRIER)));

        addButton(8, createLightItem(), event ->
            player.getInventory().addItem(new ItemStack(Material.LIGHT)));

        addButton(22, createDebugStickItem(), event ->
            player.getInventory().addItem(new ItemStack(Material.DEBUG_STICK)));

        addBackButton();
        addCloseButton();
    }

    private ItemStack createCommandBlockItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder();
        return new ItemBuilder(Material.COMMAND_BLOCK)
            .name("Bloc de commande", NamedTextColor.GOLD, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createChainCommandBlockItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder();
        return new ItemBuilder(Material.CHAIN_COMMAND_BLOCK)
            .name("Bloc de commande en chaîne", NamedTextColor.GREEN, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createRepeatingCommandBlockItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder();
        return new ItemBuilder(Material.REPEATING_COMMAND_BLOCK)
            .name("Bloc de commande à répétition", NamedTextColor.AQUA, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createCommandBlockMinecartItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder();
        return new ItemBuilder(Material.COMMAND_BLOCK_MINECART)
            .name("Wagonnet à bloc de commande", NamedTextColor.DARK_RED, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createStructureBlockItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder();
        return new ItemBuilder(Material.STRUCTURE_BLOCK)
            .name("Bloc de structure", NamedTextColor.DARK_PURPLE, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createJigsawBlockItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder();
        return new ItemBuilder(Material.JIGSAW)
            .name("Bloc de puzzle", NamedTextColor.DARK_PURPLE, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createStructureVoidItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder();
        return new ItemBuilder(Material.STRUCTURE_VOID)
            .name("Vide de structure", NamedTextColor.DARK_AQUA, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createBarrierItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder();
        return new ItemBuilder(Material.BARRIER)
            .name("Barrière invisible", NamedTextColor.RED, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createLightItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder();
        return new ItemBuilder(Material.LIGHT)
            .name("Lumière", NamedTextColor.YELLOW, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createDebugStickItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder();
        return new ItemBuilder(Material.DEBUG_STICK)
                .name("Debug Stick", NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

}

