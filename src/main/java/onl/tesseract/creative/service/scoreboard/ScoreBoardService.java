package onl.tesseract.creative.service.scoreboard;

import onl.tesseract.core.persistence.hibernate.boutique.TPlayerInfoService;
import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.domain.scoreBoard.Board;
import onl.tesseract.creative.domain.scoreBoard.PlayerRankBoard;
import onl.tesseract.creative.domain.scoreBoard.PlayerTimeMoneyBoard;
import onl.tesseract.creative.service.rank.PlayerRankService;
import onl.tesseract.creative.service.timeplayed.PlayerTimePlayedService;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class ScoreBoardService implements Listener {

    private final PlayerRankService playerRankService;
    private final TPlayerInfoService tplayerInfoService;
    private final PlayerTimePlayedService playerTimePlayedService;

    private final Map<UUID, Boolean> playerScoreboardStatus = new LinkedHashMap<>();
    private final Map<Player, Board> boards = new LinkedHashMap<>();

    public ScoreBoardService(PlayerRankService playerRankService,
                             TPlayerInfoService tplayerInfoService,
                             PlayerTimePlayedService playerTimePlayedService) {
        this.playerRankService = playerRankService;
        this.tplayerInfoService = tplayerInfoService;
        this.playerTimePlayedService = playerTimePlayedService;
    }

    public void setupPlayer(Player player) {
        Board board = createBoard(player, select(player));
        boards.put(player, board);
    }

    public void removePlayer(Player player) {
        boards.remove(player);
        // On garde le choix « scoreboard masqué » pour la prochaine connexion
        playerScoreboardStatus.remove(player.getUniqueId(), Boolean.TRUE);
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        removePlayer(event.getPlayer());
    }

    private Board createBoard(Player player, Class<? extends Board> clazz) {
        if (PlayerRankBoard.class.equals(clazz)) {
            PlayerRankBoard board = new PlayerRankBoard(player, playerRankService, playerTimePlayedService, tplayerInfoService);
            board.setup();
            return board;
        }
        if (PlayerTimeMoneyBoard.class.equals(clazz)) {
            PlayerTimeMoneyBoard board = new PlayerTimeMoneyBoard(player, playerTimePlayedService);
            board.setup();
            return board;
        }
        throw new IllegalStateException("Board Class Not Found");
    }

    @Scheduled(fixedRate = 1L, timeUnit = TimeUnit.SECONDS, scheduler = "bukkitScheduler")
    public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            Class<? extends Board> desiredClass = select(player);
            Board currentBoard = boards.get(player);
            if (Boolean.FALSE.equals(playerScoreboardStatus.get(player.getUniqueId()))) {
                continue;
            }
            if (currentBoard == null || !currentBoard.getClass().equals(desiredClass)) {
                Board newBoard = createBoard(player, desiredClass);
                boards.put(player, newBoard);
            } else {
                currentBoard.update();
            }
        }

        // Nettoyage des joueurs déconnectés
        boards.keySet().retainAll(Bukkit.getOnlinePlayers());
    }



    public void hideScoreboard(Player player) {
        player.setScoreboard(Bukkit.getScoreboardManager().getNewScoreboard());
        playerScoreboardStatus.put(player.getUniqueId(), false);
    }

    public void showScoreboard(Player player) {
        player.setScoreboard(Bukkit.getScoreboardManager().getMainScoreboard());
        playerScoreboardStatus.put(player.getUniqueId(), true);
        setupPlayer(player);
    }

    public Class<? extends Board> select(Player player) {
        if (playerRankService.getPlayerRank(player.getUniqueId()).compareTo(PlayerRank.BATISSEUR) < 0) {
            return PlayerRankBoard.class;
        } else {
            return PlayerTimeMoneyBoard.class;
        }
    }
}
