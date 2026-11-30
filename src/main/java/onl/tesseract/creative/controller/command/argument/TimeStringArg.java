package onl.tesseract.creative.controller.command.argument;

import onl.tesseract.commandBuilder.CommandArgument;
import onl.tesseract.commandBuilder.CommandArgumentBuilderSteps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public final class TimeStringArg extends CommandArgument<String> {

    public TimeStringArg(String name) {
        super(name);
    }

    @Override
    public void define(CommandArgumentBuilderSteps.Parser<String> builder) {
        builder.parser((input, env) -> input)
            .tabCompleter((input, env) -> {
                List<String> timeUnits = Arrays.asList("second", "minute", "hour", "day", "month");
                List<String> result = new ArrayList<>();
                for (String it : timeUnits) {
                    if (it.startsWith(input.toLowerCase(Locale.ROOT))) {
                        result.add(it);
                    }
                }
                return result;
            });
    }
}
