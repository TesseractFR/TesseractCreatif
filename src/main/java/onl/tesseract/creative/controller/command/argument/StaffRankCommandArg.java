package onl.tesseract.creative.controller.command.argument;

import onl.tesseract.commandBuilder.CommandArgument;
import onl.tesseract.commandBuilder.CommandArgumentBuilderSteps;
import onl.tesseract.creative.domain.rank.StaffRank;

import java.util.ArrayList;
import java.util.List;

public final class StaffRankCommandArg extends CommandArgument<StaffRank> {

    public StaffRankCommandArg(String name) {
        super(name);
    }

    @Override
    public void define(CommandArgumentBuilderSteps.Parser<StaffRank> builder) {
        builder.parser((input, env) -> StaffRank.valueOf(input))
            .tabCompleter((input, env) -> {
                List<String> names = new ArrayList<>();
                for (StaffRank it : StaffRank.values()) {
                    names.add(it.name());
                }
                return names;
            })
            .errorHandler(IllegalArgumentException.class, "Rang invalide");
    }
}
