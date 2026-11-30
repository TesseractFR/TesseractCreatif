package onl.tesseract.creative.repository.generic.home;

import java.util.UUID;

/**
 * Identifiant d'un home : propriétaire + nom (remplace le {@code Pair<UUID, String>} Kotlin).
 */
public record HomeId(UUID owner, String name) {
}
