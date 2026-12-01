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
import onl.tesseract.lib.chat.ChatFormats;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

import static onl.tesseract.lib.util.ComponentExtensionsKt.append;


@Command(
    name = "home",
    playerOnly = true,
    args = {@Argument(value = "nom", clazz = PlayerHomeNameArg.class)})
@Component
public class HomeCommand extends CommandContext {

    private final HomeService homeService;

    public HomeCommand(CommandInstanceProvider provider, HomeService homeService) {
        super(provider);
        this.homeService = homeService;
    }

    public HomeService getHomeService() {
        return homeService;
    }

    /**
     * Le type de retour {@code Object} reproduit la signature générée par Kotlin ({@code = run { try ... catch ... }}).
     * La valeur retournée est ignorée par commandBuilder.
     */
    @CommandBody
    public Object onCommand(@Env(key = "nom") String homeName, Player sender) {
        try {
            return sender.teleport(homeService.getHome(sender.getUniqueId(), homeName).getLocation());
        } catch (NoHomeFoundException e) {
            sender.sendMessage(append(ChatFormats.CHAT_ERROR, "Ce home n'existe pas !"));
            return null;
        }
    }
}
