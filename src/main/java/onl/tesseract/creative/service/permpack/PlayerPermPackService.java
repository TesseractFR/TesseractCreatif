package onl.tesseract.creative.service.permpack;

import net.milkbowl.vault.permission.Permission;
import onl.tesseract.creative.domain.permpack.PermPack;
import onl.tesseract.creative.domain.permpack.PlayerPermPackInfo;
import onl.tesseract.creative.repository.generic.permpack.PlayerPermPackInfoRepository;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

/**
 * Service to interact with player perm pack.
 */
@Service
public class PlayerPermPackService {

    private final PlayerPermPackInfoRepository repository;

    public PlayerPermPackService(PlayerPermPackInfoRepository repository) {
        this.repository = repository;
    }

    public void updatePermission(Permission permission, Player player) {
        for (PermPack permPack : PermPack.values()) {
            permission.playerRemoveGroup(player, permPack.getGroupPerm());
        }
        if (getTimeLeftArceon(player.getUniqueId()).isPositive()) {
            permission.playerAddGroup(null, player, PermPack.ARCEON.getGroupPerm());
        }
        if (getTimeLeftMetaBrush(player.getUniqueId()).isPositive()) {
            permission.playerAddGroup(null, player, PermPack.META_BRUSH.getGroupPerm());
        }
        if (getTimeLeftEzedit(player.getUniqueId()).isPositive()) {
            permission.playerAddGroup(null, player, PermPack.EZEDIT.getGroupPerm());
        }
    }

    public void addTimeLeftArceon(UUID uuid, Duration duration) {
        PlayerPermPackInfo playerPermPackInfo = getOrCreatePlayerPermPackInfo(uuid);
        Instant arceonInstant = playerPermPackInfo.getArceonExpirationDate();
        if (arceonInstant == null || arceonInstant.compareTo(Instant.now()) <= 0) {
            arceonInstant = Instant.now();
        }
        playerPermPackInfo.setArceonExpirationDate(arceonInstant.plus(duration));
        repository.save(playerPermPackInfo);
    }

    public Duration getTimeLeftArceon(UUID uuid) {
        PlayerPermPackInfo playerPermPackInfo = getOrCreatePlayerPermPackInfo(uuid);
        Instant arceonInstant = playerPermPackInfo.getArceonExpirationDate();
        if (arceonInstant == null || arceonInstant.compareTo(Instant.now()) <= 0) {
            arceonInstant = Instant.now();
        }
        return Duration.between(Instant.now(), arceonInstant);
    }

    public void addTimeLeftEzedit(UUID uuid, Duration duration) {
        PlayerPermPackInfo playerPermPackInfo = getOrCreatePlayerPermPackInfo(uuid);
        Instant ezeditInstant = playerPermPackInfo.getEzeditExpirationDate();
        if (ezeditInstant == null || ezeditInstant.compareTo(Instant.now()) <= 0) {
            ezeditInstant = Instant.now();
        }
        playerPermPackInfo.setEzeditExpirationDate(ezeditInstant.plus(duration));
        repository.save(playerPermPackInfo);
    }

    public Duration getTimeLeftEzedit(UUID uuid) {
        PlayerPermPackInfo playerPermPackInfo = getOrCreatePlayerPermPackInfo(uuid);
        Instant ezeditInstant = playerPermPackInfo.getEzeditExpirationDate();
        if (ezeditInstant == null || ezeditInstant.compareTo(Instant.now()) <= 0) {
            ezeditInstant = Instant.now();
        }
        return Duration.between(Instant.now(), ezeditInstant);
    }


    public void addTimeLeftMetaBrush(UUID uuid, Duration duration) {
        PlayerPermPackInfo playerPermPackInfo = getOrCreatePlayerPermPackInfo(uuid);
        Instant metaBrushInstant = playerPermPackInfo.getMetaBrushExpirationDate();
        if (metaBrushInstant == null || metaBrushInstant.compareTo(Instant.now()) <= 0) {
            metaBrushInstant = Instant.now();
        }
        playerPermPackInfo.setMetaBrushExpirationDate(metaBrushInstant.plus(duration));
        repository.save(playerPermPackInfo);
    }

    public Duration getTimeLeftMetaBrush(UUID uuid) {
        PlayerPermPackInfo playerPermPackInfo = getOrCreatePlayerPermPackInfo(uuid);
        Instant metaBrushInstant = playerPermPackInfo.getMetaBrushExpirationDate();
        if (metaBrushInstant == null || metaBrushInstant.compareTo(Instant.now()) <= 0) {
            metaBrushInstant = Instant.now();
        }
        return Duration.between(Instant.now(), metaBrushInstant);
    }

    private PlayerPermPackInfo getOrCreatePlayerPermPackInfo(UUID player) {
        PlayerPermPackInfo info = repository.getById(player);
        return info != null ? info : new PlayerPermPackInfo(player);
    }


}
