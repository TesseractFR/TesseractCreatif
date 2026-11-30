package onl.tesseract.creative.service.rank;

import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.domain.rank.PlayerRankInfo;
import onl.tesseract.creative.domain.rank.StaffRank;
import onl.tesseract.creative.repository.generic.rank.PlayerRankInfoRepository;
import onl.tesseract.creative.service.player.PermissionService;
import onl.tesseract.creative.service.timeplayed.PlayerTimePlayedService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Service to interact with player's rank.
 */
@Service
public class PlayerRankService {

    private final PlayerRankInfoRepository repository;
    private final PermissionService permissionService;
    private final PlayerTimePlayedService timePlayedService;

    public PlayerRankService(PlayerRankInfoRepository repository,
                             PermissionService permissionService,
                             PlayerTimePlayedService timePlayedService) {
        this.repository = repository;
        this.permissionService = permissionService;
        this.timePlayedService = timePlayedService;
    }

    public void setPlayerRank(UUID player, PlayerRank playerRank) {
        PlayerRankInfo rankInfo = getOrCreatePlayerRankInfo(player);
        rankInfo.setPlayerRank(playerRank);
        long playedTimeDiff = (playerRank.getHoursRequired() * 3600) - timePlayedService.getPlayerTimePlayed(player)
                .toSeconds();
        timePlayedService.setPlayerTimeBought(player, Math.max(playedTimeDiff, 0L));
        permissionService.updatePermission(player);
        repository.save(rankInfo);
        permissionService.updatePermission(player);
    }

    public PlayerRank getPlayerRank(UUID player) {
        return getOrCreatePlayerRankInfo(player).getPlayerRank();
    }

    public PlayerRank getNextPlayerRank(UUID player) {
        return PlayerRank.values()[getPlayerRank(player).ordinal() + 1];
    }

    public void setStaffRank(UUID player, StaffRank staffRank) {
        PlayerRankInfo rankInfo = getOrCreatePlayerRankInfo(player);
        rankInfo.setStaffRank(staffRank);
        repository.save(rankInfo);
    }

    public StaffRank getStaffRank(UUID player) {
        return getOrCreatePlayerRankInfo(player).getStaffRank();
    }


    private PlayerRankInfo getOrCreatePlayerRankInfo(UUID player) {
        PlayerRankInfo info = repository.getById(player);
        return info != null ? info : new PlayerRankInfo(player);
    }

    public boolean isPrestige(UUID player) {
        return getPrestige(player).isAfter(LocalDateTime.now());
    }

    public LocalDateTime getPrestige(UUID player) {
        LocalDateTime prestige = getOrCreatePlayerRankInfo(player).getPrestigeRank();
        return prestige != null ? prestige : LocalDateTime.now();
    }

    public void resetPrestige(UUID player) {
        PlayerRankInfo pri = getOrCreatePlayerRankInfo(player);
        pri.setPrestigeRank(null);
        repository.save(pri);
    }

    public void addPrestige(UUID player, long days) {
        PlayerRankInfo pri = getOrCreatePlayerRankInfo(player);
        if (pri.getPrestigeRank() == null) pri.setPrestigeRank(LocalDateTime.now());
        LocalDateTime current = pri.getPrestigeRank();
        pri.setPrestigeRank(current != null ? current.plusDays(days) : null);
        repository.save(pri);
    }
}
