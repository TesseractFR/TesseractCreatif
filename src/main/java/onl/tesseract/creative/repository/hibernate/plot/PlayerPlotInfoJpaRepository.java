package onl.tesseract.creative.repository.hibernate.plot;

import onl.tesseract.creative.repository.hibernate.plot.entity.PlayerPlotInfoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PlayerPlotInfoJpaRepository extends JpaRepository<PlayerPlotInfoEntity, UUID> {
}
