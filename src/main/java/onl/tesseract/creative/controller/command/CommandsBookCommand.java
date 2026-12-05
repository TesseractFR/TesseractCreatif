package onl.tesseract.creative.controller.command;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.creative.util.CommandsBookFactory;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

@Command(name = "commandes")
@Component
public class CommandsBookCommand extends CommandContext {

    public CommandsBookCommand(CommandInstanceProvider provider) {
        super(provider);
    }

    @CommandBody
    public boolean onCommand(Player sender) {
        CommandsBookFactory.getInstance()
                .giveGuideBook(sender);
        return true;
    }
}
