package onl.tesseract.creative.controller.command.home;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Argument;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.commandBuilder.annotation.Env;
import onl.tesseract.creative.controller.command.argument.PlayerHomeNameArg;
import onl.tesseract.creative.repository.hibernate.home.entity.NoHomeFoundException;
import onl.tesseract.creative.service.home.HomeService;
import onl.tesseract.lib.util.ChatFormats;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

import static onl.tesseract.lib.util.ComponentExtensionsKt.append;

@Command(
    name = "delhome",
    playerOnly = true,
    args = {@Argument(value = "nom", clazz = PlayerHomeNameArg.class)})
@Component
public class DelhomeCommand extends CommandContext {

    private final HomeService homeService;

    public DelhomeCommand(CommandInstanceProvider provider, HomeService homeService) {
        super(provider);
        this.homeService = homeService;
    }

    @CommandBody
    public void onCommand(@Env(key = "nom") String homeName, Player sender) throws NoHomeFoundException {
        if (homeService.exist(sender.getUniqueId(), homeName)) {
            homeService.deleteHome(sender.getUniqueId(), homeName);
            sender.sendMessage(append(ChatFormats.CHAT_SUCCESS, "Votre home " + homeName + " a bien été supprimé."));
        } else {
            sender.sendMessage(append(ChatFormats.CHAT_ERROR, "Ce home n'existe pas !"));
        }
    }
}
