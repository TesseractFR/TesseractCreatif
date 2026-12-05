package onl.tesseract.creative.controller.command;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.creative.controller.menu.SpecialBlockMenu;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

@Command(name = "blocks")
@Component
public class SpecialBlockMenuCommand extends CommandContext {

    public SpecialBlockMenuCommand(CommandInstanceProvider provider) {
        super(provider);
    }

    @CommandBody
    public boolean onCommand(Player sender) {
        new SpecialBlockMenu(sender).open(sender);
        return true;
    }
}
