package onl.tesseract.creative.repository.hibernate.nickname;

import onl.tesseract.creative.domain.nickname.Nickname;
import onl.tesseract.creative.repository.generic.nickname.NicknameRepository;
import onl.tesseract.creative.repository.hibernate.nickname.entity.NicknameEntity;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class NicknameJpaRepositoryAdapter implements NicknameRepository {

    private final NicknameJpaRepository nicknameRepository;

    public NicknameJpaRepositoryAdapter(NicknameJpaRepository nicknameRepository) {
        this.nicknameRepository = nicknameRepository;
    }

    @Override
    public Nickname getById(UUID id) {
        return nicknameRepository.findById(id)
                .map(NicknameEntity::toDomain)
                .orElse(null);
    }

    @Override
    public Nickname save(Nickname entity) {
        return nicknameRepository.save(NicknameEntity.toEntity(entity))
                .toDomain();
    }
}
