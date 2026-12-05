package onl.tesseract.creative.service.world;

import onl.tesseract.creative.domain.plot.PlotWorld;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.springframework.stereotype.Service;

@Service
public class WorldService {
    public Location getWorldSpawn(PlotWorld plotWorld) {
        World world = Bukkit.getWorld(plotWorld.getWorld());
        if (world == null) {
            throw new IllegalArgumentException("Le monde " + plotWorld.getWorld() + " n'existe pas");
        }
        return world.getSpawnLocation();
    }
}
