package onl.tesseract.creative.repository.hibernate.home;

import onl.tesseract.creative.domain.home.Home;
import onl.tesseract.creative.repository.generic.home.HomeId;
import onl.tesseract.creative.repository.generic.home.HomeRepository;
import onl.tesseract.creative.repository.hibernate.home.entity.HomeEntity;
import onl.tesseract.creative.repository.hibernate.home.entity.HomeEntityPK;
import org.springframework.stereotype.Component;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Component
public class HomeJpaRepositoryAdapter implements HomeRepository {

    private final HomeJpaRepository homeJpaRepository;

    public HomeJpaRepositoryAdapter(HomeJpaRepository homeJpaRepository) {
        this.homeJpaRepository = homeJpaRepository;
    }

    @Override
    public Home getById(HomeId id) {
        return homeJpaRepository.findById(new HomeEntityPK(id.owner(), id.name()))
                .map(HomeEntity::toDomain)
                .orElse(null);
    }

    @Override
    public Home save(Home entity) {
        return homeJpaRepository.save(HomeEntity.toEntity(entity))
                .toDomain();
    }

    @Override
    public void delete(Home home) {
        homeJpaRepository.delete(HomeEntity.toEntity(home));
    }

    @Override
    public Set<Home> getAll(UUID uuid) {
        return homeJpaRepository.findAllByHomePKUuid(uuid)
                .stream()
                .map(HomeEntity::toDomain)
                .collect(java.util.stream.Collectors.toCollection(LinkedHashSet::new));
    }
}
