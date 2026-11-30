package onl.tesseract.creative.controller.command.argument;

import onl.tesseract.commandBuilder.CommandArgument;
import onl.tesseract.commandBuilder.CommandArgumentBuilderSteps;

import java.util.Arrays;

public final class SpeedCommandArgument extends CommandArgument<Float> {

    public SpeedCommandArgument(String name) {
        super(name);
    }

    @Override
    public void define(CommandArgumentBuilderSteps.Parser<Float> builder) {
        builder.parser((input, env) -> Float.parseFloat(input))
                .tabCompleter((input, env) -> Arrays.asList("0.2", "0.5", "1", "2", "3", "4", "5", "10", "20", "50", "100"))
                .errorHandler(IllegalArgumentException.class, "Chiffre invalide");
    }
}
