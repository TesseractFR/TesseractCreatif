package onl.tesseract.creative.controller.command;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.commandBuilder.CommandInstanceProvider;
import onl.tesseract.commandBuilder.annotation.Argument;
import onl.tesseract.commandBuilder.annotation.Command;
import onl.tesseract.commandBuilder.annotation.CommandBody;
import onl.tesseract.commandBuilder.annotation.Env;
import onl.tesseract.core.event.ColoredChat;
import onl.tesseract.creative.service.nickname.NicknameService;
import onl.tesseract.lib.command.argument.StringArg;
import org.bukkit.entity.Player;

@Command(
    name = "nick",
    args = {@Argument(value = "surnom", clazz = StringArg.class, optional = true)}
)
@org.springframework.stereotype.Component
public class NickCommand extends CommandContext {

    private final NicknameService nicknameService;

    public NickCommand(CommandInstanceProvider provider, NicknameService nicknameService) {
        super(provider);
        this.nicknameService = nicknameService;
    }

    @CommandBody
    public boolean onCommand(@Env(key = "surnom") String nickname, Player sender) {
        String currentNickname = nicknameService.getNickname(sender.getUniqueId());

        if (isNullOrBlank(nickname)) {
            if (currentNickname == null) {
                sender.sendMessage(
                    Component.text("Vous n'avez pas de surnom.", NamedTextColor.RED)
                );
            } else {
                removeNickname(sender);
                sender.sendMessage(
                    Component.text("Votre surnom a été supprimé.", NamedTextColor.GREEN)
                );
            }
        } else {
            setNickname(sender, nickname);
            Component coloredNickname = ColoredChat.colorMessage(nickname);
            sender.sendMessage(
                Component.text("Votre surnom est maintenant : ", NamedTextColor.GREEN)
                        .append(coloredNickname)
            );
        }
        return true;
    }

    private void setNickname(Player player, String nickname) {
        nicknameService.setNickname(player.getUniqueId(), nickname);
        Component formattedNickname = ColoredChat.colorComponent(Component.text(nickname));
        player.displayName(formattedNickname);
        player.playerListName(formattedNickname);
    }

    private void removeNickname(Player player) {
        nicknameService.setNickname(player.getUniqueId(), null);
        player.displayName(Component.text(player.getName()));
        player.playerListName(Component.text(player.getName()));
    }

    /**
     * Équivalent exact de {@code CharSequence?.isNullOrBlank()} de Kotlin
     * (les espaces insécables sont aussi considérés comme blancs).
     */
    private static boolean isNullOrBlank(String value) {
        if (value == null) {
            return true;
        }
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (!Character.isWhitespace(c) && !Character.isSpaceChar(c)) {
                return false;
            }
        }
        return true;
    }
}
