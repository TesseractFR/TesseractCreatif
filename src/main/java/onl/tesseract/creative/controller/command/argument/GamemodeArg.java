package onl.tesseract.creative.controller.command.argument;

import onl.tesseract.commandBuilder.CommandArgument;
import onl.tesseract.commandBuilder.CommandArgumentBuilderSteps;
import org.bukkit.GameMode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public final class GamemodeArg extends CommandArgument<GameMode> {

    public GamemodeArg(String name) {
        super(name);
    }

    @Override
    public void define(CommandArgumentBuilderSteps.Parser<GameMode> builder) {
        builder.parser((input, env) ->
            switch (input.toLowerCase(Locale.ROOT)) {
                case "0", "s", "survival" -> GameMode.SURVIVAL;
                case "1", "c", "creative" -> GameMode.CREATIVE;
                case "2", "a", "adventure" -> GameMode.ADVENTURE;
                case "3", "sp", "spectator" -> GameMode.SPECTATOR;
                default -> throw new IllegalArgumentException("Mode de jeu invalide");
            }
        )
            .tabCompleter((input, env) -> {
                List<String> result = new ArrayList<>();
                for (String it : Arrays.asList("survival", "creative", "adventure", "spectator")) {
                    if (it.startsWith(input.toLowerCase(Locale.ROOT))) {
                        result.add(it);
                    }
                }
                return result;
            })
            .errorHandler(IllegalArgumentException.class, "Mode de jeu invalide");
    }
}
