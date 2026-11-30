package onl.tesseract.creative.controller.command.staff;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import onl.tesseract.commandBuilder.annotation.Argument;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.creative.controller.command.argument.TimeStringArg;
import onl.tesseract.creative.service.timeplayed.PlayerTimePlayedService;
import onl.tesseract.lib.command.argument.IntegerCommandArgument;
import onl.tesseract.lib.command.argument.PlayerArg;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Command(name = "time")
@org.springframework.stereotype.Component
public class TimeCommand {

    private static final String MSG_UNIT_INVALID_TIME = "Unité de temps invalide. Utilisez day, month, second, minute, hour.";

    private final PlayerTimePlayedService timePlayedService;

    public TimeCommand(PlayerTimePlayedService timePlayedService) {
        this.timePlayedService = timePlayedService;
    }


    @Command
    public void setPlayedTime(
        @Argument(value = "player", clazz = PlayerArg.class) Player player,
        @Argument(value = "unit", clazz = TimeStringArg.class) String unit,
        @Argument(value = "value", clazz = IntegerCommandArgument.class) int value,
        CommandSender sender
    ) {
        int totalSeconds = convertToSeconds(unit, value);
        if (totalSeconds != -1) {
            timePlayedService.setPlayerTimePlayed(player.getUniqueId(), (long) totalSeconds);
            sender.sendMessage(Component.text("Le temps de jeu de " + player.getName() + " a été défini à " + value + " " + unit + "(s).", NamedTextColor.YELLOW));
        } else {
            sender.sendMessage(Component.text(MSG_UNIT_INVALID_TIME, NamedTextColor.RED));
        }
    }

    @Command
    public void addPlayedTime(
        @Argument(value = "player", clazz = PlayerArg.class) Player player,
        @Argument(value = "unit", clazz = TimeStringArg.class) String unit,
        @Argument(value = "value", clazz = IntegerCommandArgument.class) int value,
        CommandSender sender
    ) {
        int totalSeconds = convertToSeconds(unit, value);
        if (totalSeconds != -1) {
            timePlayedService.addPlayerTimePlayed(player.getUniqueId(), (long) totalSeconds);
            sender.sendMessage(Component.text("Le temps de jeu de " + player.getName() + " a été augmenté de " + value + " " + unit + "(s).", NamedTextColor.YELLOW));
        } else {
            sender.sendMessage(Component.text(MSG_UNIT_INVALID_TIME, NamedTextColor.RED));
        }
    }

    @Command
    public void removePlayedTime(
        @Argument(value = "player", clazz = PlayerArg.class) Player player,
        @Argument(value = "unit", clazz = TimeStringArg.class) String unit,
        @Argument(value = "value", clazz = IntegerCommandArgument.class) int value,
        CommandSender sender
    ) {
        int totalSeconds = convertToSeconds(unit, value);
        if (totalSeconds != -1) {
            Duration currentTimePlayed = timePlayedService.getPlayerTimePlayed(player.getUniqueId());
            if (totalSeconds > currentTimePlayed.getSeconds()) {
                sender.sendMessage(Component.text("Erreur : Vous ne pouvez pas retirer plus de temps que ce qui a été joué (" + formatChat(currentTimePlayed) + ").", NamedTextColor.RED));
            } else {
                timePlayedService.addPlayerTimePlayed(player.getUniqueId(), -((long) totalSeconds));
                sender.sendMessage(Component.text("Le temps de jeu de " + player.getName() + " a été réduit de " + value + " " + unit + "(s).", NamedTextColor.YELLOW));
            }
        } else {
            sender.sendMessage(Component.text(MSG_UNIT_INVALID_TIME, NamedTextColor.RED));
        }
    }

    @Command
    public void getTimePlayed(
        @Argument(value = "player", clazz = PlayerArg.class) Player player,
        CommandSender sender
    ) {
        Duration timePlayed = timePlayedService.getPlayerTimePlayed(player.getUniqueId());
        String timePlayedChat = formatChat(timePlayed);
        sender.sendMessage(Component.text("Le temps de jeu de " + player.getName() + " est de " + timePlayedChat + ".", NamedTextColor.YELLOW));
    }

    @Command
    public void resetTimePlayed(
        @Argument(value = "player", clazz = PlayerArg.class) Player player,
        CommandSender sender
    ) {
        timePlayedService.setPlayerTimePlayed(player.getUniqueId(), 0);
        sender.sendMessage(Component.text("Le temps de jeu de " + player.getName() + " a été réinitialisé.", NamedTextColor.YELLOW));
    }

    private String formatChat(Duration duration) {
        long days = duration.toDays();
        long hours = duration.toHours() % 24;
        long minutes = duration.toMinutes() % 60;
        long seconds = duration.getSeconds() % 60;
        List<String> parts = new ArrayList<>();
        if (days > 0) parts.add(days + " day" + (days > 1 ? "s" : ""));
        if (hours > 0) parts.add(hours + " hour" + (hours > 1 ? "s" : ""));
        if (minutes > 0) parts.add(minutes + " minute" + (minutes > 1 ? "s" : ""));
        if (seconds > 0) parts.add(seconds + " second" + (seconds > 1 ? "s" : ""));
        return String.join(" ", parts);
    }

    private int convertToSeconds(String unit, int value) {
        return switch (unit.toLowerCase(Locale.ROOT)) {
            case "second", "seconds" -> value;
            case "minute", "minutes" -> value * 60;
            case "hour", "hours" -> value * 3600;
            case "day", "days" -> value * 86400;
            case "month", "months" -> value * 2592000;
            default -> -1;
        };
    }
}
