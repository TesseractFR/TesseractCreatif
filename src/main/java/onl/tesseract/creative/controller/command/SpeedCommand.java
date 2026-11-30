package onl.tesseract.creative.controller.command;

import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Argument;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.Env;
import onl.tesseract.creative.controller.command.argument.SpeedCommandArgument;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

@Command(name = "speed", playerOnly = true)
@Component
public class SpeedCommand extends CommandContext {

    private final float defaultWalkSpeed = 0.2f;
    private final float defaultFlySpeed = 0.1f;

    public SpeedCommand(CommandInstanceProvider provider) {
        super(provider);
    }

    @Command(name = "walk", args = {@Argument(value = "speed", clazz = SpeedCommandArgument.class)})
    public boolean walkSpeedCommand(@Env(key = "speed") float speed, Player sender) {
        float normalizedSpeed = Math.max(0.1f, Math.min(speed, 10f));
        sender.setWalkSpeed(coerceAtMost(defaultWalkSpeed + (normalizedSpeed - 1f) * (1.0f - defaultWalkSpeed) / 9f, 1.0f));
        sender.sendMessage("§aVotre vitesse de marche a été réglée à " + speed + ".");
        return true;
    }

    @Command(name = "fly", args = {@Argument(value = "speed", clazz = SpeedCommandArgument.class)})
    public boolean flySpeedCommand(@Env(key = "speed") float speed, Player sender) {
        float normalizedSpeed = Math.max(0.1f, Math.min(speed, 10f));
        sender.setFlySpeed(coerceAtMost(defaultFlySpeed * normalizedSpeed, 1.0f));
        sender.sendMessage("§aVotre vitesse de vol a été réglée à " + speed + ".");
        return true;
    }

    /** Équivalent de {@code Float.coerceAtMost} de Kotlin. */
    private static float coerceAtMost(float value, float maximumValue) {
        return value > maximumValue ? maximumValue : value;
    }
}
