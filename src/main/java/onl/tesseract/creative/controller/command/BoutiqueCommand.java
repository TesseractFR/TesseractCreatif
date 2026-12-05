package onl.tesseract.creative.controller.command;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.creative.controller.menu.boutique.BoutiqueMenu;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

@Command(name = "boutique")
@Component
public class BoutiqueCommand extends CommandContext {

    public BoutiqueCommand(CommandInstanceProvider provider) {
        super(provider);
    }

    @CommandBody
    public boolean onCommand(Player sender) {
        new BoutiqueMenu(sender).open(sender);
        return true;
    }
}
