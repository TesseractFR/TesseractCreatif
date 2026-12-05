package onl.tesseract.creative;

import onl.tesseract.lib.exception.ConfigurationException;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.Objects;

/**
 * Classe permettant de charger la config du plugin Créatif
 */
public final class Config {

    private static Config instance;

    private final String creativeDbHost;
    private final String creativeDbDatabase;
    private final String creativeDbUsername;
    private final String creativeDbPassword;
    private final int creativeDbPort;

    public Config(String creativeDbHost,
                  String creativeDbDatabase,
                  String creativeDbUsername,
                  String creativeDbPassword,
                  int creativeDbPort) {
        this.creativeDbHost = creativeDbHost;
        this.creativeDbDatabase = creativeDbDatabase;
        this.creativeDbUsername = creativeDbUsername;
        this.creativeDbPassword = creativeDbPassword;
        this.creativeDbPort = creativeDbPort;
    }

    /**
     * Retourne la configuration, chargée au premier appel puis mise en cache.
     */
    public static Config getInstance() {
        if (instance != null) {
            return instance;
        }
        instance = load();
        return instance;
    }

    public static Config load() {
        return load(YamlConfiguration.loadConfiguration(new File("plugins/Tesseract/config.yml")));
    }

    public static Config load(ConfigurationSection yaml) {
        return new Config(
            requireString(yaml, "creative_db_host"),
            requireString(yaml, "creative_db_database"),
            requireString(yaml, "creative_db_username"),
            requireString(yaml, "creative_db_password"),
            yaml.getInt("creative_db_port")
        );
    }

    private static String requireString(ConfigurationSection yaml, String key) {
        String value = yaml.getString(key);
        if (value == null) {
            throw new ConfigurationException("Missing configuration " + key);
        }
        return value;
    }

    public String getCreativeDbHost() {
        return creativeDbHost;
    }

    public String getCreativeDbDatabase() {
        return creativeDbDatabase;
    }

    public String getCreativeDbUsername() {
        return creativeDbUsername;
    }

    public String getCreativeDbPassword() {
        return creativeDbPassword;
    }

    public int getCreativeDbPort() {
        return creativeDbPort;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Config other)) return false;
        return Objects.equals(creativeDbHost, other.creativeDbHost)
                && Objects.equals(creativeDbDatabase, other.creativeDbDatabase)
                && Objects.equals(creativeDbUsername, other.creativeDbUsername)
                && Objects.equals(creativeDbPassword, other.creativeDbPassword)
                && creativeDbPort == other.creativeDbPort;
    }

    @Override
    public int hashCode() {
        int result = creativeDbHost.hashCode();
        result = result * 31 + creativeDbDatabase.hashCode();
        result = result * 31 + creativeDbUsername.hashCode();
        result = result * 31 + creativeDbPassword.hashCode();
        result = result * 31 + Integer.hashCode(creativeDbPort);
        return result;
    }

    @Override
    public String toString() {
        return "Config(creativeDbHost=" + creativeDbHost
                + ", creativeDbDatabase=" + creativeDbDatabase
                + ", creativeDbUsername=" + creativeDbUsername
                + ", creativeDbPassword=" + creativeDbPassword
                + ", creativeDbPort=" + creativeDbPort + ")";
    }
}
