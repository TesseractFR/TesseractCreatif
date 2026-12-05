package onl.tesseract.creative.repository.hibernate.permpack;

import onl.tesseract.creative.repository.hibernate.permpack.entity.PlayerPermPackInfoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PlayerPermPackInfoJpaRepository extends JpaRepository<PlayerPermPackInfoEntity, UUID> {
}
