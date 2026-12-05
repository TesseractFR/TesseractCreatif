package onl.tesseract.creative.service.timeplayed;

import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.domain.timeplayed.PlayerTimePlayedInfo;
import onl.tesseract.creative.repository.generic.timeplayed.PlayerTimePlayedRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;

/**
 * Service to interact with player's time played.
 */
@Service
public class PlayerTimePlayedService {

    private final PlayerTimePlayedRepository repository;

    public PlayerTimePlayedService(PlayerTimePlayedRepository repository) {
        this.repository = repository;
    }

    public Duration getPlayerTimePlayed(UUID player) {
        return getOrCreatePlayerTimePlayedInfo(player).getTimePlayed();
    }

    public void setPlayerTimePlayed(UUID player, long seconds) {
        PlayerTimePlayedInfo playerTimePlayedInfo = getOrCreatePlayerTimePlayedInfo(player);
        playerTimePlayedInfo.setTimePlayed(Duration.ofSeconds(seconds));
        repository.save(playerTimePlayedInfo);
    }

    public void addPlayerTimePlayed(UUID player, long seconds) {
        PlayerTimePlayedInfo playerTimePlayedInfo = getOrCreatePlayerTimePlayedInfo(player);
        playerTimePlayedInfo.setTimePlayed(playerTimePlayedInfo.getTimePlayed().plusSeconds(seconds));
        repository.save(playerTimePlayedInfo);
    }

    public Duration getPlayerTimeBought(UUID player) {
        return getOrCreatePlayerTimePlayedInfo(player).getTimeBougth();
    }

    public void addPlayerTimeBought(UUID player, long seconds) {
        PlayerTimePlayedInfo playerTimePlayedInfo = getOrCreatePlayerTimePlayedInfo(player);
        playerTimePlayedInfo.setTimeBougth(playerTimePlayedInfo.getTimeBougth().plusSeconds(seconds));
        repository.save(playerTimePlayedInfo);
    }

    public void setPlayerTimeBought(UUID player, long seconds) {
        PlayerTimePlayedInfo playerTimePlayedInfo = getOrCreatePlayerTimePlayedInfo(player);
        playerTimePlayedInfo.setTimeBougth(Duration.ofSeconds(seconds));
        repository.save(playerTimePlayedInfo);
    }


    public Duration getPlayerTotalTime(UUID player) {
        PlayerTimePlayedInfo playerTimePlayedInfo = getOrCreatePlayerTimePlayedInfo(player);
        return playerTimePlayedInfo.getTimePlayed().plus(playerTimePlayedInfo.getTimeBougth());
    }

    public Duration getTimeBeforeRankUp(UUID player, PlayerRank nextRank) {
        return Duration.ofHours(nextRank.getHoursRequired()).minus(getPlayerTotalTime(player));
    }

    private PlayerTimePlayedInfo getOrCreatePlayerTimePlayedInfo(UUID player) {
        PlayerTimePlayedInfo info = repository.getById(player);
        return info != null ? info : new PlayerTimePlayedInfo(player);
    }

    public Duration getNextMoneyDuration(UUID player) {
        PlayerTimePlayedInfo playerTimePlayedInfo = getOrCreatePlayerTimePlayedInfo(player);
        return playerTimePlayedInfo.getNextMoneyDuration();
    }

    public void setNextMoneyDuration(UUID player, Duration duration) {
        PlayerTimePlayedInfo playerTimePlayedInfo = getOrCreatePlayerTimePlayedInfo(player);
        playerTimePlayedInfo.setNextMoneyDuration(duration);
        repository.save(playerTimePlayedInfo);
    }

    public void addTemporalLys(UUID player, int amount) {
        PlayerTimePlayedInfo playerTimePlayedInfo = getOrCreatePlayerTimePlayedInfo(player);
        playerTimePlayedInfo.setTemporalLys(playerTimePlayedInfo.getTemporalLys() + amount);
        repository.save(playerTimePlayedInfo);
    }

    public void incrementTemporalLys(UUID player, boolean prestige) {
        if (prestige) {
            addTemporalLys(player, 2);
            return;
        }
        addTemporalLys(player, 1);
    }

    public int getTemporalLys(UUID player) {
        PlayerTimePlayedInfo playerTimePlayedInfo = getOrCreatePlayerTimePlayedInfo(player);
        return playerTimePlayedInfo.getTemporalLys();
    }

}
