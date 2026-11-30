package onl.tesseract.creative.controller.command.argument;

import onl.tesseract.commandBuilder.CommandArgument;
import onl.tesseract.commandBuilder.CommandArgumentBuilderSteps;
import onl.tesseract.creative.Creative;
import onl.tesseract.creative.domain.home.Home;
import onl.tesseract.creative.service.home.HomeService;

import java.util.ArrayList;
import java.util.List;


public final class PlayerHomeNameArg extends CommandArgument<String> {

    public PlayerHomeNameArg(String name) {
        super(name);
    }

    @Override
    public void define(CommandArgumentBuilderSteps.Parser<String> builder) {
        builder.parser((input, env) -> input)

            .tabCompleter((input, env) -> {
                List<String> names = new ArrayList<>();
                for (Home it : homeService().getAllHomes(env.getSenderAsPlayer().getUniqueId())) {
                    names.add(it.getName());
                }
                return names;
            })
            .errorHandler(NullPointerException.class, "Home introuvable");
    }

    private HomeService homeService() {
        return Creative.getPluginInstance().getSpringContext().getBean(HomeService.class);
    }
}
