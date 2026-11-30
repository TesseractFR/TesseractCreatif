package onl.tesseract.creative.util;

import onl.tesseract.core.boutique.BoutiqueService;
import onl.tesseract.creative.Creative;
import onl.tesseract.creative.service.permpack.PlayerPermPackService;
import onl.tesseract.creative.service.player.PermissionService;
import onl.tesseract.creative.service.plot.PlayerPlotService;
import onl.tesseract.creative.service.rank.PlayerRankService;
import onl.tesseract.creative.service.timeplayed.PlayerTimePlayedService;
import onl.tesseract.lib.menu.MenuService;
import onl.tesseract.lib.profile.PlayerProfileService;

/**
 * Accès aux beans Spring depuis le code non géré par Spring (menus, arguments de commande...).
 */
public final class BeanProvider {

    private BeanProvider() {
    }

    public static MenuService menuService() {
        return Creative.getPluginInstance().getSpringContext().getBean(MenuService.class);
    }

    public static PlayerTimePlayedService playerTimePlayedService() {
        return Creative.getPluginInstance().getSpringContext().getBean(PlayerTimePlayedService.class);
    }

    public static BoutiqueService boutiqueService() {
        return Creative.getPluginInstance().getSpringContext().getBean(BoutiqueService.class);
    }

    public static PlayerPermPackService permPackService() {
        return Creative.getPluginInstance().getSpringContext().getBean(PlayerPermPackService.class);
    }

    public static PlayerRankService playerRankService() {
        return Creative.getPluginInstance().getSpringContext().getBean(PlayerRankService.class);
    }

    public static PermissionService permissionService() {
        return Creative.getPluginInstance().getSpringContext().getBean(PermissionService.class);
    }

    public static PlayerPlotService playerPlotService() {
        return Creative.getPluginInstance().getSpringContext().getBean(PlayerPlotService.class);
    }

    public static PlayerProfileService playerProfileService() {
        return Creative.getPluginInstance().getSpringContext().getBean(PlayerProfileService.class);
    }
}
