package onl.tesseract.creative.controller.command;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.lib.translation.LanguageManager;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

@Command(name = "back")
@Component
public class BackCommand extends CommandContext implements Listener {

    private static final Map<UUID, Location> lastLocations = new LinkedHashMap<>();

    public BackCommand(CommandInstanceProvider provider) {
        super(provider);
    }

    public static Map<UUID, Location> getLastLocations() {
        return lastLocations;
    }

    @CommandBody
    public void onCommand(Player sender) {
        Location lastLocation = lastLocations.get(sender.getUniqueId());
        if (lastLocation != null) {
            sender.teleport(lastLocation);
            sender.sendMessage(LanguageManager.INSTANCE.get("creative.command.back.success", sender.getUniqueId()));
        } else {
            sender.sendMessage(LanguageManager.INSTANCE.get("creative.command.back.fail", sender.getUniqueId()));
        }
    }

    @EventHandler
    public void onPlayerTeleport(PlayerTeleportEvent event) {
        lastLocations.put(event.getPlayer().getUniqueId(), event.getFrom());
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        lastLocations.remove(event.getPlayer().getUniqueId());
    }
}
