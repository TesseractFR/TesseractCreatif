package onl.tesseract.creative.controller.command;

import net.kyori.adventure.text.format.NamedTextColor;
import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

@Command(name = "ec", playerOnly = true)
@Component
public class ECCommand extends CommandContext {

    public ECCommand(CommandInstanceProvider provider) {
        super(provider);
    }

    @CommandBody
    public void onCommand(Player sender) {
        if (!sender.hasPermission("tesseract.creatif.ec")) {
            sender.sendMessage(
                net.kyori.adventure.text.Component.text(
                    "Vous n'avez pas la permission d'ouvrir l'EnderChest.",
                    NamedTextColor.RED));
            return;
        }
        sender.openInventory(sender.getEnderChest());
    }
}
