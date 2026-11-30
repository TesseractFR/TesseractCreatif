package onl.tesseract.creative.repository.hibernate.home.entity;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Embedded;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import onl.tesseract.creative.domain.home.Home;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.util.Objects;

@Entity
@Table(name = "t_homes")
@Cacheable
@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class HomeEntity {

    @EmbeddedId
    private HomeEntityPK homePK;

    @Embedded
    private HomeLocationEntity homeLocation;

    /**
     * Constructeur sans argument requis par JPA.
     */
    public HomeEntity() {
    }

    public HomeEntity(HomeEntityPK homePK, HomeLocationEntity homeLocation) {
        this.homePK = homePK;
        this.homeLocation = homeLocation;
    }

    public HomeEntityPK getHomePK() {
        return homePK;
    }

    public HomeLocationEntity getHomeLocation() {
        return homeLocation;
    }

    public Home toDomain() {
        return new Home(
            homePK.getUuid(),
            homePK.getName(),
            homeLocation.toDomain());
    }

    public static HomeEntity toEntity(Home home) {
        return new HomeEntity(new HomeEntityPK(home.getOwner(), home.getName()), HomeLocationEntity.toEntity(home.getLocation()));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof HomeEntity)) return false;
        HomeEntity that = (HomeEntity) o;
        return Objects.equals(homePK, that.homePK) && Objects.equals(homeLocation, that.homeLocation);
    }

    @Override
    public int hashCode() {
        int result = homePK == null ? 0 : homePK.hashCode();
        result = result * 31 + (homeLocation == null ? 0 : homeLocation.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "HomeEntity(homePK=" + homePK + ", homeLocation=" + homeLocation + ")";
    }
}
