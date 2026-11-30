package onl.tesseract.creative.service.home;

import onl.tesseract.creative.domain.home.Home;
import onl.tesseract.creative.repository.generic.home.HomeId;
import onl.tesseract.creative.repository.generic.home.HomeRepository;
import onl.tesseract.creative.repository.hibernate.home.entity.NoHomeFoundException;
import org.bukkit.Location;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class HomeService {

    private final HomeRepository repository;

    public HomeService(HomeRepository repository) {
        this.repository = repository;
    }

    public void createHome(UUID owner, String name, Location location) {
        Home home = new Home(owner, name, location);
        repository.save(home);
    }

    protected void saveHome(Home home) {
        repository.save(home);
    }

    public void deleteHome(Home home) {
        repository.delete(home);
    }

    public Set<Home> homes(UUID owner) {
        return repository.getAll(owner);
    }

    public Home getHome(UUID uuid, String name) throws NoHomeFoundException {
        Home home = repository.getById(new HomeId(uuid, name));
        if (home == null) {
            throw new NoHomeFoundException("No home found for " + uuid + " with name " + name);
        }
        return home;
    }

    public boolean exist(UUID uuid, String home) {
        try {
            getHome(uuid, home);
            return true;
        } catch (NoHomeFoundException e) {
            return false;
        }
    }

    public Set<Home> getAllHomes(UUID owner) {
        return repository.getAll(owner);
    }

    public void deleteHome(UUID owner, String homeName) throws NoHomeFoundException {
        deleteHome(getHome(owner, homeName));
    }

    public boolean canCreateHome(UUID uniqueId) {
        return true;
    }
}
