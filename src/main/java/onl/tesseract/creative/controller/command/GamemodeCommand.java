package onl.tesseract.creative.controller.command;

import net.kyori.adventure.text.format.NamedTextColor;
import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Argument;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.commandBuilder.annotation.Env;
import onl.tesseract.creative.controller.command.argument.GamemodeArg;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

@Command(
    playerOnly = true,
    name = "gamemode",
    alias = {"gm"},
    args = {@Argument(value = "mode", clazz = GamemodeArg.class)}
)
@Component
public class GamemodeCommand extends CommandContext {

    public GamemodeCommand(CommandInstanceProvider provider) {
        super(provider);
    }

    @CommandBody
    public void onCommand(@Env(key = "mode") GameMode mode, Player sender) {
        if (sender.getGameMode() == mode) {
            sender.sendMessage(net.kyori.adventure.text.Component.text("Vous êtes déjà en mode " + mode.name() + ".", NamedTextColor.YELLOW));
            return;
        }
        sender.setGameMode(mode);
        sender.sendMessage(net.kyori.adventure.text.Component.text("Votre mode de jeu a été changé en " + mode.name() + ".", NamedTextColor.GREEN));
    }
}
