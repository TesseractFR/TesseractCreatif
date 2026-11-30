package onl.tesseract.creative.service.tpa;

import kotlin.Unit;
import net.kyori.adventure.text.Component;
import onl.tesseract.creative.Creative;
import onl.tesseract.lib.chat.ChatEntryService;
import onl.tesseract.lib.translation.LanguageManager;
import onl.tesseract.lib.util.ChatFormats;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

import static onl.tesseract.creative.util.DurationFormat.formatTime;
import static onl.tesseract.lib.util.ComponentExtensionsKt.plus;

@Service
public class TpaService {

    private final ChatEntryService chatEntryService;

    private final Map<UUID, Instant> teleportCooldowns = new LinkedHashMap<>();
    private final Map<UUID, TimedBukkitTask> requestsCooldowns = new LinkedHashMap<>();
    private final Duration teleportCooldownDuration = Duration.ofSeconds(30);
    private final Duration requestsCooldownsDuration = Duration.ofMinutes(2);

    public TpaService(ChatEntryService chatEntryService) {
        this.chatEntryService = chatEntryService;
    }

    public boolean tpaRequest(Player sender, Player dest) {
        return handleTeleportRequest(sender, dest, false);
    }

    public boolean tpaHereRequest(Player sender, Player dest) {
        return handleTeleportRequest(sender, dest, true);
    }

    private boolean handleTeleportRequest(
        Player sender,
        Player dest,
        boolean isTpaHere
    ) {
        if (dest.getName().isEmpty()) {
            sender.sendMessage(plus(ChatFormats.CHAT_ERROR, LanguageManager.INSTANCE.get("creative.tpa_manager.no_player", sender)));
            return false;
        }

        if (isOnCooldown(teleportCooldowns.get(sender.getUniqueId()), teleportCooldownDuration, sender)) return true;
        TimedBukkitTask pendingRequest = requestsCooldowns.get(sender.getUniqueId());
        if (isOnCooldown(pendingRequest != null ? pendingRequest.getRemoveInstant() : null, requestsCooldownsDuration, sender)) return true;

        askTeleport(sender, dest, isTpaHere);
        return true;
    }

    private boolean isOnCooldown(
        Instant lastUse,
        Duration duration,
        Player sender
    ) {
        if (lastUse != null && Duration.between(lastUse, Instant.now()).compareTo(duration) < 0) {
            Duration remaining = duration.minus(Duration.between(lastUse, Instant.now()));
            sender.sendMessage(
                plus(ChatFormats.CHAT_ERROR, LanguageManager.INSTANCE.get("creative.tpa_manager.on_cooldown", Collections.singletonMap("duration", formatTime(remaining)), sender))
            );
            return true;
        }
        return false;
    }


    private void askTeleport(Player sender, Player dest, boolean isTpaHere) {
        String sendKey = "creative.tpa_manager.send";
        String askKey = isTpaHere ? "creative.tpa_manager.ask_here" : "creative.tpa_manager.ask";
        String destAcceptKey = isTpaHere ? "creative.tpa_manager.dest_accept_here" : "creative.tpa_manager.dest_accept";
        String srcAcceptKey = isTpaHere ? "creative.tpa_manager.src_accept_here" : "creative.tpa_manager.src_accept";
        String doneKey = isTpaHere ? "creative.tpa_manager.done_here" : "creative.tpa_manager.done";

        sender.sendMessage(plus(ChatFormats.CHAT, LanguageManager.INSTANCE.get(sendKey, sender)));
        dest.sendMessage(plus(ChatFormats.CHAT, LanguageManager.INSTANCE.get(askKey, Collections.singletonMap("player", sender.displayName()), dest)));
        Component acceptButton = LanguageManager.INSTANCE.get("lib.chat.accept", dest)
                .clickEvent(
                    chatEntryService.clickCommand(dest, () -> {
                        dest.sendMessage(plus(ChatFormats.CHAT_SUCCESS, LanguageManager.INSTANCE.get(destAcceptKey, Collections.singletonMap("player", sender.displayName()), dest)));
                        sender.sendMessage(plus(ChatFormats.CHAT_SUCCESS, LanguageManager.INSTANCE.get(srcAcceptKey, sender)));

                        new BukkitRunnable() {
                            @Override
                            public void run() {
                                if (isTpaHere) {
                                    dest.teleport(sender.getLocation());
                                } else {
                                    sender.teleport(dest.getLocation());
                                }
                                requestsCooldowns.remove(sender.getUniqueId());
                                teleportCooldowns.put(sender.getUniqueId(), Instant.now());
                                sender.sendMessage(plus(ChatFormats.CHAT_SUCCESS, LanguageManager.INSTANCE.get(doneKey, dest)));
                            }
                        }.runTaskLater(Creative.getPluginInstance(), 5);
                        return Unit.INSTANCE;
                    }));

        Component denyButton = LanguageManager.INSTANCE.get("lib.chat.decline", dest)
                .clickEvent(chatEntryService.clickCommand(dest, () -> {
                    dest.sendMessage(plus(ChatFormats.CHAT_ERROR, "Demande refusée."));
                    sender.sendMessage(plus(ChatFormats.CHAT_ERROR, "Demande refusée."));
                    requestsCooldowns.remove(sender.getUniqueId());
                    return Unit.INSTANCE;
                }));

        dest.sendMessage(acceptButton.append(Component.text(" "))
                .append(denyButton));

        TimedBukkitTask resetTask = new TimedBukkitTask() {
            @Override
            public void run() {
                requestsCooldowns.remove(sender.getUniqueId());
            }
        };
        resetTask.setRemoveInstant(Instant.now());
        resetTask.runTaskLater(Creative.getPluginInstance(), requestsCooldownsDuration.getSeconds() * 20);
        requestsCooldowns.put(sender.getUniqueId(), resetTask);
    }

    private static class TimedBukkitTask extends BukkitRunnable {
        private Instant removeInstant = null;

        public Instant getRemoveInstant() {
            return removeInstant;
        }

        public void setRemoveInstant(Instant removeInstant) {
            this.removeInstant = removeInstant;
        }

        @Override
        public void run() {
            // Rien dedans (juste pour Sonar)
        }
    }
}
