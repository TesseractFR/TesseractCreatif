package onl.tesseract.creative.repository.hibernate.home.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import org.hibernate.annotations.JdbcTypeCode;

import java.sql.Types;
import java.util.Objects;
import java.util.UUID;

@Embeddable
public class HomeEntityPK {

    @Column(updatable = false, nullable = false, columnDefinition = "VARCHAR(36)")
    @JdbcTypeCode(Types.VARCHAR)
    private UUID uuid;

    @Column(updatable = false, nullable = false)
    private String name;

    /**
     * Constructeur sans argument requis par JPA.
     */
    public HomeEntityPK() {
    }

    public HomeEntityPK(UUID uuid, String name) {
        this.uuid = uuid;
        this.name = name;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof HomeEntityPK)) return false;
        HomeEntityPK that = (HomeEntityPK) o;
        return Objects.equals(uuid, that.uuid) && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        int result = uuid == null ? 0 : uuid.hashCode();
        result = result * 31 + (name == null ? 0 : name.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "HomeEntityPK(uuid=" + uuid + ", name=" + name + ")";
    }
}
