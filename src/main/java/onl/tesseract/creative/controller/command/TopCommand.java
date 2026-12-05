package onl.tesseract.creative.controller.command;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

@Command(name = "top")
@Component
public class TopCommand extends CommandContext {

    public TopCommand(CommandInstanceProvider provider) {
        super(provider);
    }

    @CommandBody
    public void onCommand(Player sender) {
            int highestY = sender.getWorld().getHighestBlockYAt(sender.getLocation());
            Location topLocation = sender.getLocation().clone();
            topLocation.setY((double) highestY);
            topLocation.setX(topLocation.getBlockX() + 0.5);
            topLocation.setZ(topLocation.getBlockZ() + 0.5);

            if (topLocation.getBlock().getType() != Material.AIR) {
                topLocation.setY(topLocation.getY() + 1.0);
            }
            topLocation.setPitch(sender.getLocation().getPitch());
            topLocation.setYaw(sender.getLocation().getYaw());
            sender.teleport(topLocation);
            sender.sendMessage("§aTéléporté(e) au point le plus haut !");
    }
}
