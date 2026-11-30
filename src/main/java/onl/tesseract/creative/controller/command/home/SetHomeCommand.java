package onl.tesseract.creative.controller.command.home;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Argument;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.creative.service.home.HomeService;
import onl.tesseract.lib.command.argument.StringArg;
import onl.tesseract.lib.util.ChatFormats;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

import static onl.tesseract.lib.util.ComponentExtensionsKt.append;

@Command(
    name = "sethome",
    playerOnly = true)
@Component
public class SetHomeCommand extends CommandContext {

    private final HomeService homeService;

    public SetHomeCommand(CommandInstanceProvider provider, HomeService homeService) {
        super(provider);
        this.homeService = homeService;
    }

    public HomeService getHomeService() {
        return homeService;
    }

    @CommandBody
    public void onCommand(@Argument(value = "nom", clazz = StringArg.class) String homeName, Player sender) {
        if (homeName == null) {
            sender.sendMessage(append(ChatFormats.CHAT_ERROR, "Vous devez entrer un nom pour le home."));
            return;
        }
        if (homeService.exist(sender.getUniqueId(), homeName)) {
            sender.sendMessage(append(ChatFormats.CHAT_ERROR, "Le home " + homeName + " existe déjà."));
            return;
        }
        Location homeLoc = sender.getLocation();
        if (homeService.canCreateHome(sender.getUniqueId())) {
            homeService.createHome(sender.getUniqueId(), homeName, homeLoc);
            sender.sendMessage(append(ChatFormats.CHAT_SUCCESS, "Votre home " + homeName + " a bien été créé."));
        }
    }

}
