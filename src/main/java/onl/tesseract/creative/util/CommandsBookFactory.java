package onl.tesseract.creative.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BookMeta;

import java.util.Objects;

import static onl.tesseract.lib.util.ComponentExtensionsKt.append;
import static onl.tesseract.lib.util.ComponentExtensionsKt.appendNewLine;

public class CommandsBookFactory {

    public static final String RED_TIRET_LINE = "-------------------";

    private static CommandsBookFactory INSTANCE = null;

    public static CommandsBookFactory getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new CommandsBookFactory();
        }
        return Objects.requireNonNull(INSTANCE);
    }

    public void giveGuideBook(Player player) {
        ItemStack book = createGuideBook();
        player.getInventory().addItem(book);
        BookMeta bookMeta = (BookMeta) book.getItemMeta();
        String title = Objects.requireNonNull(bookMeta.getTitle());
        player.sendMessage(
            append(
                Component.text("Vous avez reçu le livre : ", NamedTextColor.DARK_GREEN),
                title, NamedTextColor.GOLD, TextDecoration.ITALIC)
        );
    }

    private ItemStack createGuideBook() {
        ItemStack book = new ItemStack(Material.WRITTEN_BOOK);
        BookMeta meta = (BookMeta) book.getItemMeta();

        meta.setTitle("Le Build pour les Nuls !");
        meta.setAuthor("Tesseract");

        meta.addPages(
            createFirstPage(),
            createInfoSyntaxePage(),
            createSommairePage(),
            createFirstPlotPage(),
            createSecondePlotPage(),
            createFAWESelectionTitlePage(),
            createFAWESelectionFirstPage(),
            createFAWESelectionSecondePage(),
            createFAWESelectionThirdPage(),
            createFAWESelectionFourthPage(),
            createFAWEModifTitlePage(),
            createFAWEModifFirstPage(),
            createFAWEModifSecondPage(),
            createFAWEModifThirdPage(),
            createFAWEModifFourthPage(),
            createFAWEGenerationTitlePage(),
            createFAWEGenerationFirstPage(),
            createFAWEGenerationSecondPage(),
            createFAWEBrushTitlePage(),
            createFAWEBrushFirstPage(),
            createFAWEBrushSecondePage(),
            createLastPage()
        );

        meta.displayName(Component.text("Le Build pour les Nuls !", NamedTextColor.GOLD));
        book.setItemMeta(meta);
        return book;
    }

    private Component createLastPage() {
        Component page = Component.newline();
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.RED);
        page = appendNewLine(page);
        page = append(page, "Voilà, tu as maintenant toutes les bases pour faire la plus belle construction, alors à toi de jouer ! ;)", NamedTextColor.RED, TextDecoration.BOLD, TextDecoration.ITALIC);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.RED);
        page = appendNewLine(page);
        page = appendNewLine(page);
        return page;
    }

    private Component createFAWEBrushSecondePage() {
        Component page = Component.text("", NamedTextColor.BLACK);
        page = append(page, "- //mask <bloc> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Crée un masque et affecte le brush avec seulement le bloc.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //gmask <bloc> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Crée le masque pour tous les brushs.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = appendNewLine(page);
        page = appendNewLine(page);
        page = append(page, "D'autres brushs sont disponibles, voir sur internet.", NamedTextColor.GRAY, TextDecoration.ITALIC);
        return page;
    }

    private Component createFAWEBrushFirstPage() {
        Component page = Component.text("", NamedTextColor.BLACK);
        page = append(page, "- //brush sphere <bloc> [rayon] : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Dessiner une sphère.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //brush cylinder <bloc> [rayon] : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Dessiner un cylindre.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //brush clipboard : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Dessiner la sélection.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //brush smooth : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Lisser la structure.", NamedTextColor.BLACK);
        return page;
    }

    private Component createFAWEBrushTitlePage() {
        Component page = Component.newline();
        page = append(page, RED_TIRET_LINE, NamedTextColor.RED);
        page = appendNewLine(page);
        page = append(page, "   II - WorldEdit", NamedTextColor.RED, TextDecoration.BOLD);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.RED);
        page = appendNewLine(page);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.DARK_PURPLE);
        page = appendNewLine(page);
        page = append(page, "    4 - Brush", NamedTextColor.DARK_PURPLE, TextDecoration.BOLD);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.DARK_PURPLE);
        page = appendNewLine(page);
        page = append(page, "/!\\ SE MUNIR D'UN PINCEAU ! ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Une fois les commandes exécutées, cliquer avec le pinceau pour dessiner la figure.", NamedTextColor.BLACK);
        return page;
    }

    private Component createFAWEGenerationSecondPage() {
        Component page = Component.text("", NamedTextColor.BLACK);
        page = append(page, "- //hsphere <bloc> <rayon> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Crée une sphère creuse.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //pyramid <bloc> <hauteur> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Crée une pyramide pleine.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //hpyramid <bloc> <hauteur> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Crée une pyramide creuse.", NamedTextColor.BLACK);
        return page;
    }

    private Component createFAWEGenerationFirstPage() {
        Component page = Component.text("", NamedTextColor.BLACK);
        page = append(page, "- //cyl <bloc> <rayon> [hauteur] : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Crée un cylindre rempli (hauteur 1 par défaut).", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //hcyl <bloc> <rayon> [hauteur] : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Crée un cylindre creux (hauteur 1 par défaut).", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //sphere <bloc> <rayon> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Crée une sphère pleine.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        return page;
    }

    private Component createFAWEGenerationTitlePage() {
        Component page = Component.newline();
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.RED);
        page = appendNewLine(page);
        page = append(page, "   II - WorldEdit", NamedTextColor.RED, TextDecoration.BOLD);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.RED);
        page = appendNewLine(page);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.GOLD);
        page = appendNewLine(page);
        page = append(page, " 3 - Générations", NamedTextColor.GOLD, TextDecoration.BOLD);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.GOLD);
        return page;
    }

    private Component createFAWEModifFourthPage() {
        Component page = Component.text("", NamedTextColor.BLACK);
        page = append(page, "- //overlay <bloc> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Recouvre la sélection de <bloc>.", NamedTextColor.BLACK);
        return page;
    }

    private Component createFAWEModifThirdPage() {
        Component page = Component.text("", NamedTextColor.BLACK);
        page = append(page, "- //hollow [[épaisseur] [bloc]] : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Change l'intérieur de la sélection en [bloc] avec une épaisseur de couche externe restante.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //move [dist] [direction] : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Bouge la sélection d'une certaine distance, dans une direction (N/E/S/W).", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //stack [nombre] : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Duplique la sélection [nombre] fois.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        return page;
    }

    private Component createFAWEModifSecondPage() {
        Component page = Component.text("", NamedTextColor.BLACK);
        page = append(page, "- //walls <bloc> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Crée des murs en <bloc> sur toute la bordure de la sélection.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //faces <bloc> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Délimite toute la sélection par un remplissage des bordures par <bloc>.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        return page;
    }

    private Component createFAWEModifFirstPage() {
        Component page = Component.text("", NamedTextColor.BLACK);
        page = append(page, "- //set <bloc> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Remplit la sélection de <bloc>.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //replace [bloc1] <bloc2> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Remplace [bloc1] par <bloc2> dans la sélection.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //center <bloc> ou //middle <bloc> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Remplit le milieu de la sélection par <bloc>.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        return page;
    }

    private Component createFAWEModifTitlePage() {
        Component page = Component.newline();
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.RED);
        page = appendNewLine(page);
        page = append(page, "   II - WorldEdit", NamedTextColor.RED, TextDecoration.BOLD);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.RED);
        page = appendNewLine(page);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.DARK_RED);
        page = appendNewLine(page);
        page = append(page, "2 - Modifications de la sélection", NamedTextColor.DARK_RED, TextDecoration.BOLD);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.DARK_RED);
        return page;
    }

    private Component createFAWESelectionFourthPage() {
        Component page = Component.text("", NamedTextColor.BLACK);
        page = append(page, "- //schematic save <nom> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Sauvegarde la sélection comme schematic, disponible sur le serveur (penser à //copy avant).", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //download : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Télécharge le schématic, cliquer sur le lien dans le tchat (penser à //copy avant).", NamedTextColor.BLACK);
        return page;
    }

    private Component createFAWESelectionThirdPage() {
        Component page = Component.text("", NamedTextColor.BLACK);
        page = append(page, "- //undo : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Annule la dernière opération.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //rotate <angle en °> : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Tourne la sélection d'un angle (penser à //copy avant).", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //flip [direction] : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Retourne la sélection selon une direction (N/E/S/O), ou vers le point de vue du joueur.", NamedTextColor.BLACK);
        return page;
    }

    private Component createFAWESelectionSecondePage() {
        Component page = Component.text("", NamedTextColor.BLACK);
        page = append(page, "- //paste : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Colle la structure + blocs d'air autour complétant la sélection, écrasant les structures existantes.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //paste -a : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Colle la sélection sans modifier les structures existantes.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        return page;
    }

    private Component createFAWESelectionFirstPage() {
        Component page = Component.text("", NamedTextColor.BLACK);
        page = append(page, "- //pos1 et //pos2 : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Sélection d'un pavé avec 2 extrémités diagonales.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //wand : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "(Alternative) Reçois la hache de sélection, suivre les indications.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //copy : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Copie la structure là où le joueur se trouve.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- //cut : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Coupe la sélection en la copiant.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        return page;
    }

    private Component createFAWESelectionTitlePage() {
        Component page = Component.newline();
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.RED);
        page = appendNewLine(page);
        page = append(page, "   II - WorldEdit", NamedTextColor.RED, TextDecoration.BOLD);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.RED);
        page = appendNewLine(page);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.DARK_AQUA);
        page = appendNewLine(page);
        page = append(page, "1 - Sélection et schématics", NamedTextColor.DARK_AQUA, TextDecoration.BOLD);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.DARK_AQUA);
        return page;
    }

    private Component createSecondePlotPage() {
        Component page = Component.text("", NamedTextColor.BLACK);
        page = append(page, "- /p visit <pseudo> [n°] : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Visiter un plot de joueur (défaut 1).", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- /p home [n°] : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Téléportation à ton plot (défaut 1).", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- /p merge : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Regroupe 2 plots consécutifs pour en faire un plus grand.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- /p flag : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Change les paramètres du plot (heure, météo...).", NamedTextColor.BLACK);
        return page;
    }

    private Component createFirstPlotPage() {
        Component page = Component.text(RED_TIRET_LINE, NamedTextColor.DARK_GREEN);
        page = appendNewLine(page);
        page = append(page, "   I - Les plots", NamedTextColor.DARK_GREEN, TextDecoration.BOLD);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.DARK_GREEN);
        page = appendNewLine(page);
        page = append(page, "- /mondes : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Menu des mondes.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- /p (/plot) auto : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Claim le plot vide le plus proche dans le monde actuel.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- /p claim : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Claim le plot dans lequel tu te trouves (si libre).", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- /p clear : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Vide le plot.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- /p delete : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Supprime le plot.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- /p add : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Ajoute un joueur sur le plot (peut construire si tu es connecté).", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = append(page, "- /p trust : ", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, "Ajoute un joueur sur le plot (peut construire en ton absence).", NamedTextColor.BLACK);
        page = appendNewLine(page);
        return page;
    }

    private Component createSommairePage() {
        Component page = Component.text(RED_TIRET_LINE, NamedTextColor.BLUE);
        page = append(page, "       Sommaire", NamedTextColor.BLUE, TextDecoration.BOLD);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.BLUE);
        page = appendNewLine(page);
        page = appendNewLine(page);
        page = append(page, "I - Les plots p.4", NamedTextColor.DARK_GREEN);
        page = appendNewLine(page);
        page = appendNewLine(page);
        page = append(page, "II - WorldEdit", NamedTextColor.RED);
        page = appendNewLine(page);
        page = append(page, " 1 - Sélections et ", NamedTextColor.DARK_AQUA);
        page = appendNewLine(page);
        page = append(page, " schématics p.6", NamedTextColor.DARK_AQUA);
        page = appendNewLine(page);
        page = append(page, " 2 - Modifications p.11", NamedTextColor.DARK_RED);
        page = appendNewLine(page);
        page = append(page, " 3 - Générations p.16", NamedTextColor.GOLD);
        page = appendNewLine(page);
        page = append(page, " 4 - Brush p.19", NamedTextColor.DARK_PURPLE);
        return page;
    }

    private Component createInfoSyntaxePage() {
        Component page = Component.text(RED_TIRET_LINE, NamedTextColor.DARK_RED);
        page = appendNewLine(page);
        page = append(page, " /!\\ INFO SYNTAXE", NamedTextColor.DARK_RED, TextDecoration.BOLD);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.DARK_RED);
        page = appendNewLine(page);
        page = append(page, "Dans les commandes qui vont suivre :", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = appendNewLine(page);
        page = append(page, "- Les arguments ", NamedTextColor.BLACK);
        page = append(page, "[...]", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, " sont en option.", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = appendNewLine(page);
        page = append(page, "- Les arguments ", NamedTextColor.BLACK);
        page = append(page, "<...>", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, " sont ", NamedTextColor.BLACK);
        page = append(page, "OBLIGATOIRES ", NamedTextColor.RED, TextDecoration.BOLD);
        page = append(page, "!", NamedTextColor.BLACK);
        page = appendNewLine(page);
        page = appendNewLine(page);
        page = append(page, "   Bonne lecture ;)", NamedTextColor.GRAY, TextDecoration.ITALIC);
        return page;
    }

    private Component createFirstPage() {
        Component page = Component.text(RED_TIRET_LINE, NamedTextColor.RED);
        page = appendNewLine(page);
        page = append(page, "   LE BUILD POUR", NamedTextColor.RED, TextDecoration.BOLD);
        page = appendNewLine(page);
        page = append(page, "     LES NULS !", NamedTextColor.RED, TextDecoration.BOLD);
        page = appendNewLine(page);
        page = append(page, RED_TIRET_LINE, NamedTextColor.RED);
        page = appendNewLine(page);
        page = append(page, "Dans ce livre, vous trouverez les ", NamedTextColor.BLACK);
        page = append(page, "commandes essentielles", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, " pour bien démarrer sur le serveur Créatif grâce à nos nombreux outils. Avec cela, vous deviendrez un ", NamedTextColor.BLACK);
        page = append(page, "pro builder", NamedTextColor.BLACK, TextDecoration.BOLD);
        page = append(page, " !", NamedTextColor.BLACK);
        return page;
    }
}
