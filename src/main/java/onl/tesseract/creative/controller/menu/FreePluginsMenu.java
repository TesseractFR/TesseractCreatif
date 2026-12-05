package onl.tesseract.creative.controller.menu;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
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

import static onl.tesseract.lib.util.ComponentExtensionsKt.append;

public final class FreePluginsMenu extends Menu {

    private static final Component axiomLink = append(append(Component.text("---------------\n", NamedTextColor.AQUA),
            "Lien pour Axiom", NamedTextColor.AQUA, TextDecoration.BOLD),
            "\n---------------", NamedTextColor.AQUA)
        .clickEvent(ClickEvent.openUrl("https://modrinth.com/mod/axiom"));

    private static final Component voiceChatLink = append(append(Component.text("---------------\n", NamedTextColor.LIGHT_PURPLE),
            "Lien Chat Vocal", NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD),
            "\n---------------", NamedTextColor.LIGHT_PURPLE)
        .clickEvent(ClickEvent.openUrl("https://modrinth.com/plugin/simple-voice-chat"));

    private static final Component schematicImportLink = append(append(Component.text("---------------------\n", NamedTextColor.RED),
            "FAWE Schematic Import", NamedTextColor.RED, TextDecoration.BOLD),
            "\n---------------------", NamedTextColor.RED)
        .clickEvent(ClickEvent.openUrl("https://schem.intellectualsites.com/fawe/"));

    public FreePluginsMenu() {
        this(null);
    }

    public FreePluginsMenu(Menu previous) {
        super(MenuSize.Three,
            Component.text("Plugins gratuits", NamedTextColor.DARK_GREEN, TextDecoration.BOLD),
            previous);
    }

    @Override
    public void placeButtons(Player viewer) {
        fill(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ").build());
        for (int slot : Arrays.asList(1, 4, 7, 9, 12, 14, 17, 20, 24)) {
            addButton(
                slot,
                new ItemBuilder(Material.BLUE_STAINED_GLASS_PANE).name(" ", NamedTextColor.WHITE)
                    .build(), event -> {});
        }
        addButton(0, createSchematicImportItem(), event -> {
            viewer.closeInventory();
            viewer.sendMessage(schematicImportLink);
        });
        addButton(10, createBuilderUtilitiesItem(), event -> {});
        addButton(2, createHdbItem(), event -> {});
        addButton(12, createGoPaintItem(), event -> {});
        addButton(4, createFaweItem(), event -> {});
        addButton(14, createEasyArmorStandsItem(), event -> {});
        addButton(6, createAxiomItem(), event -> {
            viewer.closeInventory();
            viewer.sendMessage(axiomLink);
        });
        addButton(16, createGoBrushItem(), event -> {});
        addButton(8, createSimpleVoiceChatItem(), event -> {
            viewer.closeInventory();
            viewer.sendMessage(voiceChatLink);
        });

        addButton(22, createVoxelSniperItem(), event -> {});

        addBackButton();
        addCloseButton();
    }

    private ItemStack createSchematicImportItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Ce plugin vous permet de copier des constructions d'un monde à un autre facilement.", NamedTextColor.GRAY)
            .append(" Cliquez", NamedTextColor.RED)
            .append(" pour vous rediriger vers le site permettant l'import de schématics.", NamedTextColor.GRAY);

        return new ItemBuilder(Material.BOOK)
            .name("Schematic Import", NamedTextColor.RED, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createFaweItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Avec FAWE, vous pouvez copier et coller de grandes zones de blocs en un clin d'œil, et bien plus encore !", NamedTextColor.GRAY)
            .append(" Découvrez les commandes de base dans ", NamedTextColor.GRAY)
            .append("Le Build pour les Nuls", NamedTextColor.GOLD, TextDecoration.ITALIC)
            .append(", faites ", NamedTextColor.GRAY)
            .append("/commandes ", NamedTextColor.RED)
            .append("pour le recevoir.", NamedTextColor.GRAY);
        return new ItemBuilder(Material.WOODEN_AXE)
            .name("FastAsyncWorldEdit (FAWE)", NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createBuilderUtilitiesItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Ce plugin vous donne des outils géniaux comme le speed et le no-clip pour construire sans effort.", NamedTextColor.GRAY)
            .append(" Vous pouvez aussi changer les couleurs des blocs en un instant.", NamedTextColor.GRAY);
        return new ItemBuilder(Material.DIAMOND_BOOTS)
            .name("Builder Utilities", NamedTextColor.AQUA, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createEasyArmorStandsItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Placez, positionnez et habillez des porte-armures avec une interface facile à utiliser. Faites", NamedTextColor.GRAY)
            .append(" /eas give", NamedTextColor.RED)
            .append(" pour recevoir le bâton, puis", NamedTextColor.GRAY)
            .append(" clic gauche", NamedTextColor.RED)
            .append(" pour ouvrir l'interface.", NamedTextColor.GRAY);
        return new ItemBuilder(Material.ARMOR_STAND)
            .name("Easy Armor Stands (EAS)", NamedTextColor.DARK_GREEN, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createVoxelSniperItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Grade disponible à partir du rang ", NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD)
            .append("BÂTISSEUR ", NamedTextColor.BLUE, TextDecoration.BOLD)
            .append("!", NamedTextColor.LIGHT_PURPLE)
            .newline().newline()
            .append("Libérez votre créativité avec les outils et pinceaux puissants de VoxelSniper. Façonnez des montagnes, sculptez des grottes et peignez des mondes avec une grande finesse.", NamedTextColor.GRAY)
            .append(" Transformez des blocs en chefs-d'œuvre impressionnants qui émerveilleront les autres !", NamedTextColor.GRAY);
        return new ItemBuilder(Material.ARROW)
            .name("VoxelSniper", NamedTextColor.DARK_AQUA, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createGoBrushItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("GoBrush vous permet de sculpter le terrain comme un artiste ! ", NamedTextColor.GRAY)
            .append("Cliquez avec un silex en main ", NamedTextColor.RED)
            .append("pour ouvrir le menu et créez des collines, des vallées et d'autres formes impressionnantes avec facilité.", NamedTextColor.GRAY);
        return new ItemBuilder(Material.FLINT)
            .name("GoBrush", NamedTextColor.YELLOW, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createGoPaintItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("GoPaint est l'outil parfait pour modifier la texture du terrain. ", NamedTextColor.GRAY)
            .append("Cliquez avec une plume en main ", NamedTextColor.RED)
            .append("pour ouvrir le menu, afin de changer la couleur de votre sol et donner vie à vos créations.", NamedTextColor.GRAY);
        return new ItemBuilder(Material.FEATHER)
            .name("GoPaint", NamedTextColor.DARK_RED, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createHdbItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("HDB vous permet d'ajouter des têtes décoratives à vos constructions, les rendant plus colorés et uniques. Faites la commande ", NamedTextColor.GRAY)
            .append("/hdb ", NamedTextColor.RED)
            .append("pour ouvrir le menu. ", NamedTextColor.GRAY);
        return new ItemBuilder(Material.PLAYER_HEAD)
            .name("Head DataBase (HDB)", NamedTextColor.GOLD, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createAxiomItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Nécessite le mod client Axiom via Fabric (GRATUIT) !", NamedTextColor.GOLD, TextDecoration.BOLD)
            .newline()
            .append("(Cliquez pour obtenir le lien d'installation)", NamedTextColor.YELLOW, TextDecoration.ITALIC)
            .newline().newline()
            .append("Axiom, nouveau plugin révolutionnaire de construction ! En maintenant la touche", NamedTextColor.GRAY)
            .append(" Alt ", NamedTextColor.RED, TextDecoration.BOLD)
            .append("de votre clavier, l'avenir du build est entre vos mains.", NamedTextColor.GRAY);
        return new ItemBuilder(Material.ENDER_PEARL)
            .name("Axiom", NamedTextColor.BLUE, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createSimpleVoiceChatItem() {
        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Nécessite le mod client Simple Voice Chat via Fabric/Forge (GRATUIT) !", NamedTextColor.GOLD, TextDecoration.BOLD)
            .newline()
            .append("(Cliquez pour obtenir le lien d'installation)", NamedTextColor.YELLOW, TextDecoration.ITALIC)
            .newline().newline()
            .append("Avec ce chat de proximité intégré, jouez avec les autres joueurs ou créez des groupes entre " +
                    "amis pour plus de fun sur le serveur !", NamedTextColor.GRAY)
            .append(" Pour ouvrir le menu, cliquer sur la touche", NamedTextColor.GRAY)
            .append(" V ", NamedTextColor.RED, TextDecoration.BOLD)
            .append("de votre clavier, rien de plus simple.", NamedTextColor.GRAY);
        return new ItemBuilder(Material.GOAT_HORN)
            .name("Simple Voice Chat", NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }
}
