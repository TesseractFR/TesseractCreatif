package onl.tesseract.creative.service.player;

import net.milkbowl.vault.permission.Permission;
import onl.tesseract.creative.Creative;
import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.domain.rank.Rank;
import onl.tesseract.creative.domain.rank.StaffRank;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

import static onl.tesseract.creative.util.BeanProvider.playerPlotService;
import static onl.tesseract.creative.util.BeanProvider.playerRankService;

//TODO NE DEVRAIT PAS UTIISER LES AUTRES SERVICES
@Service
public class PermissionService {

    public PermissionService() {
    }

    public void updatePermission(UUID uuid) {
        OfflinePlayer player = Bukkit.getOfflinePlayer(uuid);
        Permission permissions = Objects.requireNonNull(Creative.getPluginInstance().getPermissions());
        //Unset Perm
        Consumer<Rank> playerUnrankConsumer = (Rank rank) ->
            permissions.playerRemoveGroup(
                null,
                player, rank.getPermGroup()
            );
        PlayerRank playerRank = playerRankService().getPlayerRank(uuid);
        StaffRank staffRank = playerRankService().getStaffRank(uuid);
        permissions.playerAddGroup(null, player, playerRank.getPermGroup());
        if (staffRank != null) {
            permissions.playerAddGroup(null, player, staffRank.getPermGroup());
        }
        if (playerRankService().isPrestige(uuid)) {
            permissions.playerAddGroup(null, player, "prestige");
        }
        Arrays.stream(PlayerRank.values())
                .filter((Rank it) -> !Objects.equals(it, playerRank))
                .forEach(playerUnrankConsumer);
        Arrays.stream(StaffRank.values())
                .filter((Rank it) -> !Objects.equals(it, staffRank))
                .forEach(playerUnrankConsumer);
        playerPlotService().resetPermission(permissions, player);
    }
}
