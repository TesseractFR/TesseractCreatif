package onl.tesseract.creative.config;

import org.bukkit.configuration.file.YamlConfiguration;

import javax.naming.ConfigurationException;
import java.io.File;
import java.util.Objects;

/**
 * Classe permettant de charger la config du plugin Créatif
 */
public final class Config {

    private static Config INSTANCE = null;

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

    private static Config load() throws ConfigurationException {
        File file = new File("plugins/Tesseract/config.yml");
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
        return new Config(
            requireString(yaml, "creative_db_host"),
            requireString(yaml, "creative_db_database"),
            requireString(yaml, "creative_db_username"),
            requireString(yaml, "creative_db_password"),
            yaml.getInt("creative_db_port")
        );
    }

    private static String requireString(YamlConfiguration yaml, String key) throws ConfigurationException {
        String value = yaml.getString(key);
        if (value == null) {
            throw new ConfigurationException("Missing configuration " + key);
        }
        return value;
    }

    public static Config getInstance() throws ConfigurationException {
        if (INSTANCE == null) {
            INSTANCE = load();
        }
        return Objects.requireNonNull(INSTANCE);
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
