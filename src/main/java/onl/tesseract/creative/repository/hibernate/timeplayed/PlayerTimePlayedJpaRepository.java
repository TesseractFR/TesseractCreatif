package onl.tesseract.creative.repository.hibernate.timeplayed;

import onl.tesseract.creative.repository.hibernate.timeplayed.entity.PlayerTimePlayedInfoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PlayerTimePlayedJpaRepository extends JpaRepository<PlayerTimePlayedInfoEntity, UUID> {
}
