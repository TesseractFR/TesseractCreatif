package onl.tesseract.creative.repository.hibernate.home;

import onl.tesseract.creative.repository.hibernate.home.entity.HomeEntity;
import onl.tesseract.creative.repository.hibernate.home.entity.HomeEntityPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface HomeJpaRepository extends JpaRepository<HomeEntity, HomeEntityPK> {
    List<HomeEntity> findAllByHomePKUuid(UUID uuid);
}
