package onl.tesseract.creative.controller.command;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.core.Config;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

@Command(name = "spawn", playerOnly = true)
@Component
public class SpawnCommand extends CommandContext {

    public SpawnCommand(CommandInstanceProvider provider) {
        super(provider);
    }

    @CommandBody
    public void onCommand(Player sender) {
        sender.teleport(Config.Companion.invoke().getFirstSpawnLocation());
    }
}
