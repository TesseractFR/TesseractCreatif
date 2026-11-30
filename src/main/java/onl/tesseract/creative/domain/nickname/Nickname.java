package onl.tesseract.creative.domain.nickname;

import java.util.Objects;
import java.util.UUID;

public final class Nickname {

    private final UUID player;
    private String nickname;

    public Nickname(UUID player, String nickname) {
        this.player = player;
        this.nickname = nickname;
    }

    public UUID getPlayer() {
        return player;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Nickname other)) return false;
        return Objects.equals(player, other.player)
                && Objects.equals(nickname, other.nickname);
    }

    @Override
    public int hashCode() {
        int result = player.hashCode();
        result = result * 31 + (nickname == null ? 0 : nickname.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "Nickname(player=" + player + ", nickname=" + nickname + ")";
    }
}
