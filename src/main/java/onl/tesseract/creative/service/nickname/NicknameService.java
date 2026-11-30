package onl.tesseract.creative.service.nickname;

import onl.tesseract.creative.domain.nickname.Nickname;
import onl.tesseract.creative.repository.generic.nickname.NicknameRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class NicknameService {

    private final NicknameRepository nicknameRepository;

    public NicknameService(NicknameRepository nicknameRepository) {
        this.nicknameRepository = nicknameRepository;
    }

    public String getNickname(UUID playerUUID) {
        Nickname nickname = getOrCreateNickname(playerUUID);
        return nickname.getNickname();
    }

    public void setNickname(UUID playerUUID, String nickname) {
        Nickname nicknameCreated = getOrCreateNickname(playerUUID);
        nicknameCreated.setNickname(nickname);
        nicknameRepository.save(nicknameCreated);
    }

    private Nickname getOrCreateNickname(UUID playerUUID) {
        Nickname nickname = nicknameRepository.getById(playerUUID);
        return nickname != null ? nickname : new Nickname(playerUUID, null);
    }
}
