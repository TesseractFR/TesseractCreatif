package onl.tesseract.creative.controller.command;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Argument;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.commandBuilder.annotation.Env;
import onl.tesseract.creative.controller.command.argument.MaterialArg;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.springframework.stereotype.Component;

@Command(
    playerOnly = true, name = "give", description = "Give item to player",
    args = {@Argument(value = "material", clazz = MaterialArg.class)})
@Component
public class GiveCommand extends CommandContext {

    public GiveCommand(CommandInstanceProvider provider) {
        super(provider);
    }

    @CommandBody
    public void onCommand(@Env(key = "material") Material material, Player sender) {
        sender.getInventory().addItem(new ItemStack(material));

    }
}
