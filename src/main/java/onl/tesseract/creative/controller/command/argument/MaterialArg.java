package onl.tesseract.creative.controller.command.argument;

import onl.tesseract.commandBuilder.CommandArgument;
import onl.tesseract.commandBuilder.CommandArgumentBuilderSteps;
import org.bukkit.Material;

import java.util.ArrayList;
import java.util.List;

public final class MaterialArg extends CommandArgument<Material> {

    public MaterialArg(String name) {
        super(name);
    }

    @Override
    public void define(CommandArgumentBuilderSteps.Parser<Material> builder) {
        builder.parser((input, env) -> Material.valueOf(input))

                .tabCompleter((input, env) -> {
                    List<String> names = new ArrayList<>();
                    for (Material mat : Material.values()) {
                        names.add(mat.name());
                    }
                    return names;
                })
                .errorHandler(NullPointerException.class, "Matériel introuvable");
    }
}
