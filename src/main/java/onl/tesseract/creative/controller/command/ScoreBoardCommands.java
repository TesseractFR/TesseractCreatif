package onl.tesseract.creative.controller.command;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.creative.service.scoreboard.ScoreBoardService;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

@Command(name = "scoreboard")
@Component
public class ScoreBoardCommands extends CommandContext {

    private final ScoreBoardService scoreBoardCore;

    public ScoreBoardCommands(CommandInstanceProvider provider, ScoreBoardService scoreBoardCore) {
        super(provider);
        this.scoreBoardCore = scoreBoardCore;
    }

    @Command(name = "afficher")
    public void enableScoreBoard(Player sender) {
        scoreBoardCore.showScoreboard(sender);
    }

    @Command(name = "masquer")
    public void disableScoreBoard(Player sender) {
        scoreBoardCore.hideScoreboard(sender);
    }
}
