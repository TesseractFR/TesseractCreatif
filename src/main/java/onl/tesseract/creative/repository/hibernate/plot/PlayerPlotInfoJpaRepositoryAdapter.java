package onl.tesseract.creative.repository.hibernate.plot;

import onl.tesseract.creative.domain.plot.PlayerPlotInfo;
import onl.tesseract.creative.repository.generic.plot.PlayerPlotInfoRepository;
import onl.tesseract.creative.repository.hibernate.plot.entity.PlayerPlotInfoEntity;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class PlayerPlotInfoJpaRepositoryAdapter implements PlayerPlotInfoRepository {

    private final PlayerPlotInfoJpaRepository repository;

    public PlayerPlotInfoJpaRepositoryAdapter(PlayerPlotInfoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public PlayerPlotInfo getById(UUID id) {
        return repository.findById(id)
                .map(PlayerPlotInfoEntity::toDomain)
                .orElse(null);
    }

    @Override
    public PlayerPlotInfo save(PlayerPlotInfo entity) {
        return repository.save(PlayerPlotInfoEntity.toEntity(entity))
                .toDomain();
    }
}
