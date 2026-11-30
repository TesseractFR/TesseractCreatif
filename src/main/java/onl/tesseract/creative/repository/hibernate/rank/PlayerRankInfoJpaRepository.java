package onl.tesseract.creative.repository.hibernate.rank;

import onl.tesseract.creative.repository.hibernate.rank.entity.PlayerRankInfoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PlayerRankInfoJpaRepository extends JpaRepository<PlayerRankInfoEntity, UUID> {
}
