package onl.tesseract.creative.controller.command.argument;

import onl.tesseract.commandBuilder.CommandArgument;
import onl.tesseract.commandBuilder.CommandArgumentBuilderSteps;
import onl.tesseract.creative.domain.rank.PlayerRank;

import java.util.ArrayList;
import java.util.List;

public final class PlayerRankCommandArg extends CommandArgument<PlayerRank> {

    public PlayerRankCommandArg(String name) {
        super(name);
    }

    @Override
    public void define(CommandArgumentBuilderSteps.Parser<PlayerRank> builder) {
        builder.parser((input, env) -> PlayerRank.valueOf(input))
            .tabCompleter((input, env) -> {
                List<String> names = new ArrayList<>();
                for (PlayerRank it : PlayerRank.values()) {
                    names.add(it.name());
                }
                return names;
            })
            .errorHandler(IllegalArgumentException.class, "Rang invalide");
    }
}
