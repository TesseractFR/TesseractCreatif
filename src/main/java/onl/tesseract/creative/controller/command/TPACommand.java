package onl.tesseract.creative.controller.command;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Argument;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.commandBuilder.annotation.Env;
import onl.tesseract.creative.service.tpa.TpaService;
import onl.tesseract.lib.command.argument.PlayerArg;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

@Command(name = "tpa", args = {@Argument(value = "joueur", clazz = PlayerArg.class)})
@Component
public class TPACommand extends CommandContext {

    private final TpaService tpaService;

    public TPACommand(CommandInstanceProvider provider, TpaService tpaService) {
        super(provider);
        this.tpaService = tpaService;
    }

    @CommandBody
    public boolean onCommand(@Env(key = "joueur") Player target, Player sender) {
        return tpaService.tpaRequest(sender, target);
    }
}
