package onl.tesseract.creative.repository.hibernate.timeplayed;

import jakarta.annotation.PreDestroy;
import onl.tesseract.creative.domain.timeplayed.PlayerTimePlayedInfo;
import onl.tesseract.creative.repository.generic.timeplayed.PlayerTimePlayedRepository;
import onl.tesseract.creative.repository.hibernate.timeplayed.entity.PlayerTimePlayedInfoEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class PlayerTimePlayedJpaRepositoryAdapter implements PlayerTimePlayedRepository {

    private final PlayerTimePlayedJpaRepository repository;

    private final ConcurrentHashMap<UUID, PlayerTimePlayedInfo> inMemoryEntities = new ConcurrentHashMap<>();
    private final Set<UUID> toPersist = ConcurrentHashMap.newKeySet();

    public PlayerTimePlayedJpaRepositoryAdapter(PlayerTimePlayedJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public PlayerTimePlayedInfo getById(UUID id) {
        PlayerTimePlayedInfo cached = inMemoryEntities.get(id);
        if (cached != null) {
            return cached;
        }
        PlayerTimePlayedInfo loaded = repository.findById(id)
                .map(PlayerTimePlayedInfoEntity::toDomain)
                .orElse(null);
        if (loaded != null) {
            inMemoryEntities.put(id, loaded);
        }
        return loaded;
    }

    @Override
    public PlayerTimePlayedInfo save(PlayerTimePlayedInfo entity) {
        inMemoryEntities.put(entity.getUuid(), entity);
        toPersist.add(entity.getUuid());
        return entity;
    }

    // Méthode de flush à appeler toutes les minutes
    @Scheduled(fixedRate = 60_000)
    public void flushToDatabase() {
        List<UUID> ids = new ArrayList<>(toPersist);
        toPersist.clear();

        List<PlayerTimePlayedInfo> toFlush = new ArrayList<>();
        for (UUID id : ids) {
            PlayerTimePlayedInfo info = inMemoryEntities.get(id);
            if (info != null) {
                toFlush.add(info);
            }
        }
        if (!toFlush.isEmpty()) {
            List<PlayerTimePlayedInfoEntity> entities = new ArrayList<>(toFlush.size());
            for (PlayerTimePlayedInfo info : toFlush) {
                entities.add(PlayerTimePlayedInfoEntity.toEntity(info));
            }
            repository.saveAll(entities);
        }
    }

    @PreDestroy
    public void flushOnShutdown() {
        flushToDatabase();
    }
}
