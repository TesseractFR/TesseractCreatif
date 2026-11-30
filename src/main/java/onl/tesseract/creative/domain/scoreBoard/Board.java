package onl.tesseract.creative.domain.scoreBoard;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Criteria;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public abstract class Board {

    private final Player player;
    private final Scoreboard scoreboard;
    private final Objective objective;

    private final Map<Integer, Team> teams = new LinkedHashMap<>();

    public Board(Player player) {
        this.player = player;
        this.scoreboard = Bukkit.getScoreboardManager().getNewScoreboard();
        this.objective = scoreboard.registerNewObjective("sidebar", Criteria.DUMMY, getTitle());
        this.objective.setDisplaySlot(DisplaySlot.SIDEBAR);
        player.setScoreboard(scoreboard);
    }

    public Player getPlayer() {
        return player;
    }

    protected Scoreboard getScoreboard() {
        return scoreboard;
    }

    protected Objective getObjective() {
        return objective;
    }

    /** Titre du scoreboard */
    public final Component getTitle() {
        return Component.text("play.tesseract.onl", NamedTextColor.BLUE, TextDecoration.BOLD);
    }

    /** Initialisation des lignes du scoreboard */
    public abstract void setup();

    /** Mise à jour des lignes dynamiques */
    public abstract void update();

    /** Crée une ligne statique, qui ne change jamais */
    protected final void createStaticLine(int index, String content) {
        String entry = content; // Unique
        objective.getScore(entry).setScore(index);
    }

    /** Crée une ligne dynamique avec Team */
    protected final void createDynamicLine(int index, Component prefix) {
        createDynamicLine(index, prefix, Component.empty());
    }

    /** Crée une ligne dynamique avec Team */
    protected final void createDynamicLine(int index, Component prefix, Component suffix) {
        String entry = String.valueOf(ChatColor.COLOR_CHAR) + (char) ('a' + index); // Unique invisible color code
        Team team = scoreboard.registerNewTeam("line" + index);
        team.addEntry(entry);
        team.prefix(prefix);
        team.suffix(suffix);
        objective.getScore(entry).setScore(index);
        teams.put(index, team);
    }

    /** Met à jour une ligne dynamique */
    protected final void updateLine(int index, Component prefix, Component suffix) {
        Team team = teams.get(index);
        if (team != null) {
            if (prefix != null) team.prefix(prefix);
            if (suffix != null) team.suffix(suffix);
        }
    }

    public final ChatColor toChatColor(TextColor color) {
        if (Objects.equals(color, NamedTextColor.GREEN)) return ChatColor.GREEN;
        if (Objects.equals(color, NamedTextColor.LIGHT_PURPLE)) return ChatColor.LIGHT_PURPLE;
        if (Objects.equals(color, NamedTextColor.DARK_PURPLE)) return ChatColor.DARK_PURPLE;
        if (Objects.equals(color, NamedTextColor.DARK_BLUE)) return ChatColor.DARK_BLUE;
        if (Objects.equals(color, NamedTextColor.BLUE)) return ChatColor.BLUE;
        if (Objects.equals(color, NamedTextColor.AQUA)) return ChatColor.AQUA;
        return ChatColor.WHITE;
    }
}
