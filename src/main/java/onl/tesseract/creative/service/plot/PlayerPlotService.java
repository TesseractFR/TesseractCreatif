package onl.tesseract.creative.service.plot;

import net.milkbowl.vault.permission.Permission;
import onl.tesseract.creative.domain.plot.PlayerPlotInfo;
import onl.tesseract.creative.domain.plot.PlotWorld;
import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.repository.generic.plot.PlayerPlotInfoRepository;
import onl.tesseract.creative.service.rank.PlayerRankService;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Service to interact with player's plots.
 */
@Service
public class PlayerPlotService {

    private final PlayerPlotInfoRepository repository;
    private final PlayerRankService playerRankService;

    public PlayerPlotService(PlayerPlotInfoRepository repository, PlayerRankService playerRankService) {
        this.repository = repository;
        this.playerRankService = playerRankService;
    }

    public int getPlayerBonusPlot(UUID uuid, PlotWorld plotWorld) {
        PlayerPlotInfo plotInfo = getOrCreatePlayerPlotInfo(uuid);
        return switch (plotWorld) {
            case WORLD_100 -> plotInfo.getNbPlot100();
            case WORLD_250 -> plotInfo.getNbPlot250();
            case WORLD_500 -> plotInfo.getNbPlot500();
            case WORLD_1000 -> plotInfo.getNbPlot1000();
            case WORLD_EVENT -> 0;
        };
    }

    public int getPlayerTotalPlot(UUID uuid, PlotWorld plotWorld) {
        PlayerRank playerRank = playerRankService.getPlayerRank(uuid);
        return getPlayerBonusPlot(uuid, plotWorld) + switch (plotWorld) {
            case WORLD_100 -> playerRank.getRankPlot().getPlot100();
            case WORLD_250 -> playerRank.getRankPlot().getPlot250();
            case WORLD_500 -> playerRank.getRankPlot().getPlot500();
            case WORLD_1000 -> playerRank.getRankPlot().getPlot1000();
            case WORLD_EVENT -> 1;
        };
    }

    public void resetPermission(Permission permission, OfflinePlayer player) {
        resetPlotWorldPermission(permission, player, PlotWorld.WORLD_100);
        resetPlotWorldPermission(permission, player, PlotWorld.WORLD_250);
        resetPlotWorldPermission(permission, player, PlotWorld.WORLD_500);
        resetPlotWorldPermission(permission, player, PlotWorld.WORLD_1000);
    }

    private void resetPlotWorldPermission(Permission permission, OfflinePlayer player, PlotWorld plotWorld) {

        int playerTotalPlot = getPlayerTotalPlot(player.getUniqueId(), plotWorld);
        for (int i = 0; i < playerTotalPlot; i++) {
            permission.playerRemove(
                plotWorld.getWorld(), player,
                "plots.plot." + i);
        }
        permission.playerAdd(
            plotWorld.getWorld(), player,
            "plots.plot." + playerTotalPlot);
    }

    private PlayerPlotInfo getOrCreatePlayerPlotInfo(UUID player) {
        PlayerPlotInfo info = repository.getById(player);
        return info != null ? info : new PlayerPlotInfo(player);
    }

    public void addPlot(Player player, PlotWorld plotWorld) {
        PlayerPlotInfo plotInfo = getOrCreatePlayerPlotInfo(player.getUniqueId());
        switch (plotWorld) {
            case WORLD_100 -> plotInfo.setNbPlot100(plotInfo.getNbPlot100() + 1);
            case WORLD_250 -> plotInfo.setNbPlot250(plotInfo.getNbPlot250() + 1);
            case WORLD_500 -> plotInfo.setNbPlot500(plotInfo.getNbPlot500() + 1);
            case WORLD_1000 -> plotInfo.setNbPlot1000(plotInfo.getNbPlot1000() + 1);
            case WORLD_EVENT -> throw new IllegalArgumentException();
        }
        repository.save(plotInfo);
    }
}
