package onl.tesseract.creative.repository.hibernate.nickname;

import onl.tesseract.creative.repository.hibernate.nickname.entity.NicknameEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface NicknameJpaRepository extends JpaRepository<NicknameEntity, UUID> {
}
