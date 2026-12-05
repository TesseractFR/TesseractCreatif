package onl.tesseract.creative.controller.command;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.creative.controller.menu.PluginsToolsMenu;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

@Command(name = "outils")
@Component
public class PluginsToolsMenuCommand extends CommandContext {

    public PluginsToolsMenuCommand(CommandInstanceProvider provider) {
        super(provider);
    }

    @CommandBody
    public boolean onCommand(Player sender) {
        new PluginsToolsMenu().open(sender);
        return true;
    }
}
