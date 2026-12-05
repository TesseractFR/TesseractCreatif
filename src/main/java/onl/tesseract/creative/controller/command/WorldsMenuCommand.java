package onl.tesseract.creative.controller.command;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.creative.controller.menu.TPWorldMenu;
import onl.tesseract.creative.service.world.WorldService;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

@Command(name = "mondes")
@Component
public class WorldsMenuCommand extends CommandContext {

    private final WorldService worldService;

    public WorldsMenuCommand(CommandInstanceProvider provider, WorldService worldService) {
        super(provider);
        this.worldService = worldService;
    }

    @CommandBody
    public boolean onCommand(Player sender) {
        new TPWorldMenu(worldService).open(sender);
        return true;
    }
}
