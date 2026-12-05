package onl.tesseract.creative.controller.command;

import net.kyori.adventure.text.format.NamedTextColor;
import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.springframework.stereotype.Component;

@Command(name = "hat", playerOnly = true)
@Component
public class HatCommand extends CommandContext {

    public HatCommand(CommandInstanceProvider provider) {
        super(provider);
    }

    @CommandBody
    public void onCommand(Player sender) {
        if (!sender.hasPermission("tesseract.creatif.hat")) {
            sender.sendMessage(
                net.kyori.adventure.text.Component.text(
                    "Vous n'avez pas la permission d'utiliser cette commande.",
                    NamedTextColor.RED));
            return;
        }

        ItemStack itemInHand = sender.getInventory().getItemInMainHand();
        ItemStack helmet = sender.getInventory().getHelmet();

        if (helmet != null && !helmet.getType().isAir()) {
            sender.sendMessage(net.kyori.adventure.text.Component.text("Vous avez déjà un chapeau sur la tête.", NamedTextColor.RED));
            return;
        }
        if (itemInHand.getType().isAir()) {
            sender.sendMessage(
                net.kyori.adventure.text.Component.text(
                    "Prenez un objet en main pour l'équiper sur votre tête !",
                    NamedTextColor.RED));
            return;
        }
        sender.getInventory().setHelmet(itemInHand);
        sender.getInventory().setItemInMainHand(null);
        sender.sendMessage(net.kyori.adventure.text.Component.text("Bravo, vous avez un nouveau chapeau magnifique !", NamedTextColor.GREEN));
    }
}
