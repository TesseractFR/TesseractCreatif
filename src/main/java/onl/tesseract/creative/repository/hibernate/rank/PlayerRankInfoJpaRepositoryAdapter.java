package onl.tesseract.creative.repository.hibernate.rank;

import onl.tesseract.creative.domain.rank.PlayerRankInfo;
import onl.tesseract.creative.repository.generic.rank.PlayerRankInfoRepository;
import onl.tesseract.creative.repository.hibernate.rank.entity.PlayerRankInfoEntity;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class PlayerRankInfoJpaRepositoryAdapter implements PlayerRankInfoRepository {

    private final PlayerRankInfoJpaRepository repository;

    public PlayerRankInfoJpaRepositoryAdapter(PlayerRankInfoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public PlayerRankInfo getById(UUID id) {
        return repository.findById(id)
                .map(PlayerRankInfoEntity::toDomain)
                .orElse(null);
    }

    @Override
    public PlayerRankInfo save(PlayerRankInfo entity) {
        return repository.save(PlayerRankInfoEntity.toEntity(entity))
                .toDomain();
    }

}
