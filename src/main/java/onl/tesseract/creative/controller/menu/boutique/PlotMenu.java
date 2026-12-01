package onl.tesseract.creative.controller.menu.boutique;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.creative.domain.plot.PlotWorld;
import onl.tesseract.creative.service.player.PermissionService;
import onl.tesseract.creative.service.plot.PlayerPlotService;
import onl.tesseract.creative.util.HeadConstante;
import onl.tesseract.lib.itembuilder.CustomHeadItemBuilder;
import onl.tesseract.lib.itembuilder.ItemBuilder;
import onl.tesseract.lib.menu.Menu;
import onl.tesseract.lib.menu.MenuSize;
import onl.tesseract.lib.profile.PlayerProfileService;
import onl.tesseract.lib.service.ServiceContainer;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.EnumSet;

import static onl.tesseract.creative.util.BeanProvider.permissionService;
import static onl.tesseract.creative.util.BeanProvider.playerPlotService;

public final class PlotMenu extends BoutiqueCoreMenu {

    private final PlayerPlotService playerPlotService = playerPlotService();
    private final PermissionService permissionService = permissionService();

    public enum PlotType {
        PLOT100(100, PlotWorld.WORLD_100),
        PLOT250(225, PlotWorld.WORLD_250),
        PLOT500(450, PlotWorld.WORLD_500),
        PLOT1000(900, PlotWorld.WORLD_1000),
        ;

        private final int price;
        private final PlotWorld plotWorld;

        PlotType(int price, PlotWorld plotWorld) {
            this.price = price;
            this.plotWorld = plotWorld;
        }

        public int getPrice() {
            return price;
        }

        public PlotWorld getPlotWorld() {
            return plotWorld;
        }
    }

    public PlotMenu(Player player) {
        this(player, null);
    }

    public PlotMenu(Player player, Menu previous) {
        super(
            MenuSize.Three,
            Component.text("Achetez de nouveaux plots", NamedTextColor.BLUE, TextDecoration.BOLD),
            previous,
            player
        );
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
        addPlotButton(10, HeadConstante.tete100, PlotType.PLOT100);
        addPlotButton(12, HeadConstante.tete250, PlotType.PLOT250);
        addPlotButton(14, HeadConstante.tete500, PlotType.PLOT500);
        addPlotButton(16, HeadConstante.tete1000, PlotType.PLOT1000);

        addBackButton();
        addCloseButton();
    }


    public void addPlotButton(int index, CustomHeadItemBuilder head, PlotType plotType) {
        addButton(
            index,
            head.name("Plot " + plotType.getPlotWorld().getWorld() + " ", NamedTextColor.DARK_PURPLE, TextDecoration.BOLD)
                    .lore()
                    .newline()
                    .append("Prix : ", NamedTextColor.GRAY)
                    .newline()
                    .append(plotType.getPrice() + " ", NamedTextColor.YELLOW,
                        EnumSet.of(TextDecoration.BOLD, TextDecoration.ITALIC))
                    .append("lys d'or/temporels", NamedTextColor.YELLOW, TextDecoration.ITALIC)
                    .newline()
                    .newline()
                    .append("--- Clic gauche ---", NamedTextColor.LIGHT_PURPLE)
                    .newline()
                    .append("Acheter en lys d'or", NamedTextColor.AQUA)
                    .newline()
                    .append("--- Clic droit ---", NamedTextColor.LIGHT_PURPLE)
                    .newline()
                    .append("Acheter en lys temporels", NamedTextColor.AQUA)

                    .buildLore()
                    .build(ServiceContainer.get(PlayerProfileService.class)), event -> {
                if (event.isRightClick()) {
                    buyPlotLysTemporel(plotType);
                } else if (event.isLeftClick()) {
                    buyPlotLysDor(plotType);
                }
            });
    }

    private void buyPlotLysTemporel(PlotType plotType) {
        confirmBuyLysTemporel(
            getPlayer(),
            plotType.getPrice(),
            Component.text("Confirmer l'achat d'un plot " + plotType.getPrice() + " pour " + plotType.getPrice() + " lys temporels."), paid -> {
            playerPlotService.addPlot(
                getPlayer(),
                plotType.getPlotWorld());
            permissionService.updatePermission(getPlayer().getUniqueId());
        });
    }

    private void buyPlotLysDor(PlotType plotType) {
        confirmBuyLysDor(
            getPlayer(),
            plotType.getPrice(),
            Component.text("Confirmer l'achat d'un plot " + plotType.getPrice() + " pour " + plotType.getPrice() + " lys d'or."), paid -> {
            playerPlotService.addPlot(
                getPlayer(),
                plotType.getPlotWorld());
            permissionService.updatePermission(getPlayer().getUniqueId());
        });
    }


}
