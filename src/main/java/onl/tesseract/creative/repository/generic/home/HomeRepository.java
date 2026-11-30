package onl.tesseract.creative.repository.generic.home;

import onl.tesseract.creative.domain.home.Home;
import onl.tesseract.creative.repository.generic.Repository;

import java.util.Set;
import java.util.UUID;

public interface HomeRepository extends Repository<Home, HomeId> {
    void delete(Home home);

    Set<Home> getAll(UUID uuid);
}
