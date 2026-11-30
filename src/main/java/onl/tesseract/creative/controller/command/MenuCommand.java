package onl.tesseract.creative.controller.command;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.core.persistence.hibernate.boutique.TPlayerInfoService;
import onl.tesseract.creative.controller.menu.MenuMenu;
import onl.tesseract.creative.service.plot.PlayerPlotService;
import onl.tesseract.creative.service.rank.PlayerRankService;
import onl.tesseract.creative.service.timeplayed.PlayerTimePlayedService;
import onl.tesseract.creative.service.world.WorldService;
import onl.tesseract.lib.profile.PlayerProfileService;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

@Command(name = "menu")
@Component
public class MenuCommand extends CommandContext {

    private final WorldService worldService;
    private final PlayerRankService playerRankService;
    private final PlayerTimePlayedService playerTimePlayedService;
    private final PlayerPlotService playerPlotService;
    private final TPlayerInfoService tPlayerInfoService;
    private final PlayerProfileService playerProfileService;

    public MenuCommand(CommandInstanceProvider provider,
                       WorldService worldService,
                       PlayerRankService playerRankService,
                       PlayerTimePlayedService playerTimePlayedService,
                       PlayerPlotService playerPlotService,
                       TPlayerInfoService tPlayerInfoService,
                       PlayerProfileService playerProfileService) {
        super(provider);
        this.worldService = worldService;
        this.playerRankService = playerRankService;
        this.playerTimePlayedService = playerTimePlayedService;
        this.playerPlotService = playerPlotService;
        this.tPlayerInfoService = tPlayerInfoService;
        this.playerProfileService = playerProfileService;
    }

    public WorldService getWorldService() {
        return worldService;
    }

    public PlayerRankService getPlayerRankService() {
        return playerRankService;
    }

    public PlayerTimePlayedService getPlayerTimePlayedService() {
        return playerTimePlayedService;
    }

    public PlayerPlotService getPlayerPlotService() {
        return playerPlotService;
    }

    public TPlayerInfoService getTPlayerInfoService() {
        return tPlayerInfoService;
    }

    public PlayerProfileService getPlayerProfileService() {
        return playerProfileService;
    }

    @CommandBody
    public boolean onCommand(Player sender) {
        new MenuMenu(
            worldService,
            playerRankService,
            playerTimePlayedService, playerPlotService, tPlayerInfoService, playerProfileService, sender).open(sender);
        return true;
    }
}
