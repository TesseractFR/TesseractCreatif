package onl.tesseract.creative.repository.hibernate.home.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import org.bukkit.Bukkit;
import org.bukkit.Location;

import java.util.Objects;

@Embeddable
public class HomeLocationEntity {

    @Column(updatable = false, nullable = false)
    private double x;
    @Column(updatable = false, nullable = false)
    private double y;
    @Column(updatable = false, nullable = false)
    private double z;
    @Column(updatable = false, nullable = false)
    private String world;

    /**
     * Constructeur sans argument requis par JPA.
     */
    public HomeLocationEntity() {
    }

    public HomeLocationEntity(double x, double y, double z, String world) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.world = world;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public String getWorld() {
        return world;
    }

    public Location toDomain() {
        return new Location(Bukkit.getWorld(world), x, y, z);
    }

    public static HomeLocationEntity toEntity(Location location) {
        return new HomeLocationEntity(location.getX(), location.getY(), location.getZ(), location.getWorld().getName());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof HomeLocationEntity)) return false;
        HomeLocationEntity that = (HomeLocationEntity) o;
        return Double.compare(x, that.x) == 0
                && Double.compare(y, that.y) == 0
                && Double.compare(z, that.z) == 0
                && Objects.equals(world, that.world);
    }

    @Override
    public int hashCode() {
        int result = Double.hashCode(x);
        result = result * 31 + Double.hashCode(y);
        result = result * 31 + Double.hashCode(z);
        result = result * 31 + (world == null ? 0 : world.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "HomeLocationEntity(x=" + x + ", y=" + y + ", z=" + z + ", world=" + world + ")";
    }
}
