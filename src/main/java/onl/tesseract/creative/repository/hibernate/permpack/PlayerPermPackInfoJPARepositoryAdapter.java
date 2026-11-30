package onl.tesseract.creative.repository.hibernate.permpack;

import onl.tesseract.creative.domain.permpack.PlayerPermPackInfo;
import onl.tesseract.creative.repository.generic.permpack.PlayerPermPackInfoRepository;
import onl.tesseract.creative.repository.hibernate.permpack.entity.PlayerPermPackInfoEntity;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class PlayerPermPackInfoJPARepositoryAdapter implements PlayerPermPackInfoRepository {

    private final PlayerPermPackInfoJpaRepository repository;

    public PlayerPermPackInfoJPARepositoryAdapter(PlayerPermPackInfoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public PlayerPermPackInfo getById(UUID id) {
        return repository.findById(id)
                .map(PlayerPermPackInfoEntity::toDomain)
                .orElse(null);
    }

    @Override
    public PlayerPermPackInfo save(PlayerPermPackInfo entity) {
        return repository.save(PlayerPermPackInfoEntity.toEntity(entity))
                .toDomain();
    }

}
