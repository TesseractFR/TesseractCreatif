package onl.tesseract.creative.repository.hibernate.nickname.entity;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import onl.tesseract.creative.domain.nickname.Nickname;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "t_player_nicknames")
@Cacheable
@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class NicknameEntity {

    @Id
    @Column(updatable = false, nullable = false, columnDefinition = "VARCHAR(36)", unique = true)
    @JdbcTypeCode(
        Types.VARCHAR
    )
    private UUID uuid;

    @Column(nullable = true)
    private String nickname;

    /**
     * Constructeur sans argument requis par JPA.
     */
    public NicknameEntity() {
    }

    public NicknameEntity(UUID uuid, String nickname) {
        this.uuid = uuid;
        this.nickname = nickname;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getNickname() {
        return nickname;
    }

    public Nickname toDomain() {
        return new Nickname(uuid, nickname);
    }

    public static NicknameEntity toEntity(Nickname nickname) {
        return new NicknameEntity(nickname.getPlayer(), nickname.getNickname());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NicknameEntity)) return false;
        NicknameEntity that = (NicknameEntity) o;
        return Objects.equals(uuid, that.uuid) && Objects.equals(nickname, that.nickname);
    }

    @Override
    public int hashCode() {
        int result = uuid == null ? 0 : uuid.hashCode();
        result = result * 31 + (nickname == null ? 0 : nickname.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "NicknameEntity(uuid=" + uuid + ", nickname=" + nickname + ")";
    }
}
