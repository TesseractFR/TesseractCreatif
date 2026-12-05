package onl.tesseract.creative.domain.home;

import org.bukkit.Location;

import java.util.Objects;
import java.util.UUID;

public final class Home {

    private final UUID owner;
    private final String name;
    private final Location location;

    public Home(UUID owner, String name, Location location) {
        this.owner = owner;
        this.name = name;
        this.location = location;
    }

    public UUID getOwner() {
        return owner;
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Home other)) return false;
        return Objects.equals(owner, other.owner)
                && Objects.equals(name, other.name)
                && Objects.equals(location, other.location);
    }

    @Override
    public int hashCode() {
        int result = owner.hashCode();
        result = result * 31 + name.hashCode();
        result = result * 31 + location.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return "Home(owner=" + owner + ", name=" + name + ", location=" + location + ")";
    }
}
