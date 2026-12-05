package onl.tesseract.creative.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import onl.tesseract.lib.translation.LanguageManager;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.UUID;

/**
 * Traductions converties en {@link Component} : les fichiers de langue utilisent le format MiniMessage
 * (ex. {@code <green>[Accepter]}), alors que {@link LanguageManager#get} renvoie le texte brut.
 */
public final class Lang {

    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    private Lang() {
    }

    public static Component get(String key, Player player) {
        return MINI_MESSAGE.deserialize(LanguageManager.get(key, player));
    }

    public static Component get(String key, UUID uuid) {
        return MINI_MESSAGE.deserialize(LanguageManager.get(key, uuid));
    }

    public static Component get(String key, Map<String, ?> params, Player player) {
        return MINI_MESSAGE.deserialize(LanguageManager.get(key, params, player));
    }

    /** Nom affiché du joueur au format MiniMessage, pour l'injecter dans une traduction en gardant ses couleurs. */
    public static String displayName(Player player) {
        return MINI_MESSAGE.serialize(player.displayName());
    }
}
