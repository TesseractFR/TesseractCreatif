package onl.tesseract.creative.controller.menu;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import onl.tesseract.core.persistence.hibernate.boutique.TPlayerInfoService;
import onl.tesseract.core.vote.VoteMenu;
import onl.tesseract.creative.Creative;
import onl.tesseract.creative.controller.menu.boutique.BoutiqueMenu;
import onl.tesseract.creative.domain.plot.PlotWorld;
import onl.tesseract.creative.domain.rank.PlayerRank;
import onl.tesseract.creative.service.plot.PlayerPlotService;
import onl.tesseract.creative.service.rank.PlayerRankService;
import onl.tesseract.creative.service.timeplayed.PlayerTimePlayedService;
import onl.tesseract.creative.service.world.WorldService;
import onl.tesseract.creative.util.CommandsBookFactory;
import onl.tesseract.creative.util.DurationFormat;
import onl.tesseract.lib.menu.CustomHeadItemBuilder;
import onl.tesseract.lib.menu.ItemBuilder;
import onl.tesseract.lib.menu.Menu;
import onl.tesseract.lib.menu.MenuSize;
import onl.tesseract.lib.player.Gender;
import onl.tesseract.lib.profile.PlayerProfileService;
import onl.tesseract.lib.service.ServiceContainer;
import onl.tesseract.lib.util.ItemLoreBuilder;
import onl.tesseract.tesseractlib.menu.GenderMenu;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Locale;

import static net.kyori.adventure.text.format.NamedTextColor.AQUA;
import static net.kyori.adventure.text.format.NamedTextColor.GOLD;
import static net.kyori.adventure.text.format.NamedTextColor.GREEN;
import static onl.tesseract.lib.util.ComponentExtensionsKt.append;

public final class MenuMenu extends Menu {

    private static final CustomHeadItemBuilder teteGrades = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTdlNzgyYjQwOGY1NDU2Y2ZhZDBjNDNlOGM1MDFlZjllZmQwMTI4NjI5NzM2MGJlM2I4M2ZiMTZkYzljZDJhNSJ9fX0=",
        ""
    );
    private static final CustomHeadItemBuilder teteTPWorldMenu = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjFkZDRmZTRhNDI5YWJkNjY1ZGZkYjNlMjEzMjFkNmVmYTZhNmI1ZTdiOTU2ZGI5YzVkNTljOWVmYWIyNSJ9fX0=",
        ""
    );
    private static final CustomHeadItemBuilder tetePlotMenu = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTdmODJhY2ViOThmZTA2OWU4YzE2NmNlZDAwMjQyYTc2NjYwYmJlMDcwOTFjOTJjZGRlNTRjNmVkMTBkY2ZmOSJ9fX0=",
        ""
    );
    private static final CustomHeadItemBuilder teteGenre = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2EwOGQwZGFiYzQzNGEwOTNmMDk4YmFmNTA1YjE2NWMxNGNiZTk2NDU3M2VkOGU5ZTYxODUxNTg5MTc5NTcwIn19fQ==",
        ""
    );
    private static final CustomHeadItemBuilder teteInstagram = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTBkNDY0MTg2ZTFhNTBkZGFhMTRiZTIyNTk2MTFhNGU4NDU4NTE1YTUzNjdhOTM4OWE5Y2M3Yzg5Yzk0YTkzYiJ9fX0=",
        ""
    );
    private static final CustomHeadItemBuilder teteTiktok = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNThkMDI5ODRhNDNlNmM2OTEwZDBkOTA4YTU3ZTA0MWMzY2ZiMWRkODgxYjViNzIwYzU1NTYzZTY4MWY1OWUwZSJ9fX0=",
        ""
    );
    private static final CustomHeadItemBuilder teteFacebook = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGViNDYxMjY5MDQ0NjNmMDdlY2ZjOTcyYWFhMzczNzNhMjIzNTliNWJhMjcxODIxYjY4OWNkNTM2N2Y3NTc2MiJ9fX0=",
        ""
    );
    private static final CustomHeadItemBuilder teteDiscord = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2I5NDg0M2QzNDBhYmFkYmQ2NDAxZWY0ZWM3NGRjZWM0YjY2OTY2MTA2NWJkMWEwMWY5YTU5MDVhODkxOWM3MiJ9fX0=",
        ""
    );
    private static final CustomHeadItemBuilder teteYoutube = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzQ4ODU0NWQ1N2M5ZWVkNTJjM2U1NDdlOTZjNDVkYWJiYjdjZjVmOThkNGM4ZmU2MWRjNmY2OWFiYTBhZWY5NiJ9fX0=",
        ""
    );
    private static final CustomHeadItemBuilder teteTwitter = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTFiN2EwYzIxMGU2Y2RmNWEzNWZkODE5N2U2ZTI0YTAzODMxNWJiZTNiZGNkMWJjYzM2MzBiZjI2ZjU5ZWM1YyJ9fX0=",
        ""
    );
    private static final CustomHeadItemBuilder teteSiteWeb = new ItemBuilder(Material.PLAYER_HEAD).customHead(
        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzZmOGEyMTlmMDgwMzk0MGYxZDI3MzQ5ZmIwNTBjMzJkYzdjMDUwZGIzM2NhMWUwYjM2YzIyZjIxYjA3YmU4NiJ9fX0=",
        ""
    );
    private static final Component messageInstagram = append(append(Component.text("----------\n", NamedTextColor.LIGHT_PURPLE),
            "Instagram", NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD),
            "\n----------", NamedTextColor.LIGHT_PURPLE)
        .clickEvent(ClickEvent.openUrl("https://www.instagram.com/tesseractfr/"));
    private static final Component messageTiktok = append(append(Component.text("------\n", GOLD),
            "TikTok", GOLD, TextDecoration.BOLD),
            "\n------", GOLD)
        .clickEvent(ClickEvent.openUrl("https://www.tiktok.com/@tesseractfr?lang=fr"));
    private static final Component messageFacebook = append(append(Component.text("---------\n", NamedTextColor.BLUE),
            "Facebook", NamedTextColor.BLUE, TextDecoration.BOLD),
            "\n---------", NamedTextColor.BLUE)
        .clickEvent(ClickEvent.openUrl("https://www.facebook.com/TesseractFR?locale=fr_FR"));
    private static final Component messageDiscord = append(append(Component.text("--------\n", NamedTextColor.DARK_AQUA),
            "Discord", NamedTextColor.DARK_AQUA, TextDecoration.BOLD),
            "\n--------", NamedTextColor.DARK_AQUA)
        .clickEvent(ClickEvent.openUrl("https://discord.gg/4ajRytDJWK"));
    private static final Component messageYoutube = append(append(Component.text("--------\n", NamedTextColor.RED),
            "YouTube", NamedTextColor.RED, TextDecoration.BOLD),
            "\n--------", NamedTextColor.RED)
        .clickEvent(ClickEvent.openUrl("https://www.youtube.com/@tesseract7852"));
    private static final Component messageTwitter = append(append(Component.text("-----------\n", AQUA),
            "X (Twitter)", AQUA, TextDecoration.BOLD),
            "\n-----------", AQUA)
        .clickEvent(ClickEvent.openUrl("https://x.com/TesseractFR"));
    private static final Component messageWebsite = append(append(Component.text("-------------\n", NamedTextColor.YELLOW),
            "Site Internet", NamedTextColor.YELLOW, TextDecoration.BOLD),
            "\n-------------", NamedTextColor.YELLOW)
        .clickEvent(ClickEvent.openUrl("https://www.tesseract.onl/"));

    private final WorldService worldService;
    private final PlayerRankService playerRankService;
    private final PlayerTimePlayedService playerTimePlayedService;
    private final PlayerPlotService playerPlotService;
    private final TPlayerInfoService tPlayerInfoService;
    private final PlayerProfileService playerProfileService;
    private final Player player;

    private BukkitRunnable infoUpdateTask = null;
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public MenuMenu(WorldService worldService,
                    PlayerRankService playerRankService,
                    PlayerTimePlayedService playerTimePlayedService,
                    PlayerPlotService playerPlotService,
                    TPlayerInfoService tPlayerInfoService,
                    PlayerProfileService playerProfileService,
                    Player player) {
        super(MenuSize.Six, Component.text("Menu du Créatif", NamedTextColor.RED, TextDecoration.BOLD));
        this.worldService = worldService;
        this.playerRankService = playerRankService;
        this.playerTimePlayedService = playerTimePlayedService;
        this.playerPlotService = playerPlotService;
        this.tPlayerInfoService = tPlayerInfoService;
        this.playerProfileService = playerProfileService;
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    @Override
    public void placeButtons(Player viewer) {
        fill(
            new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name("")
                .build()
        );
        for (int slot : Arrays.asList(2, 6, 10, 12, 14, 16, 18, 26, 28, 30, 32, 34, 38, 42)) {
            addButton(slot, createBlueStainedGlassPaneItemStack(), event -> {});
        }
        addButton(11, Creative.getPluginInstance(), () -> createGradesItemStack(), event ->
            new RankMenu(this).open(viewer));
        addButton(15, Creative.getPluginInstance(), () -> createPluginsToolsItemStack(), event ->
            new PluginsToolsMenu(this).open(viewer));
        addButton(19, Creative.getPluginInstance(), () -> createBuildGuideItemStack(), event -> {
            close();
            CommandsBookFactory.getInstance().giveGuideBook(player);
        });
        addButton(21, createTPWorldMenuItemStack(), event ->
            new TPWorldMenu(worldService, this).open(viewer));

        startUpdatingPlayerInfo(viewer);

        addButton(23, Creative.getPluginInstance(), () -> createPlotMenuItemStack(), event -> { });
        addButton(25, Creative.getPluginInstance(), () -> createGenreSelectionItemStack(), event ->
            new GenderMenu(player, this).open(viewer));
        addButton(29, createBoutiqueItemStack(), event ->
            new BoutiqueMenu(player, this).open(viewer));

        addButton(31, createVoteItemStack(), event ->
            new VoteMenu(player.getUniqueId(), this).open(viewer));

        addButton(33, createSpecialBlocksItemStack(), event ->
            new SpecialBlockMenu(player, this).open(viewer));
        addButton(46, Creative.getPluginInstance(), () -> createInstagramItemStack(), event -> {
            viewer.closeInventory();
            viewer.sendMessage(messageInstagram);
        });
        addButton(47, Creative.getPluginInstance(), () -> createTiktokItemStack(), event -> {
            viewer.closeInventory();
            viewer.sendMessage(messageTiktok);
        });
        addButton(48, Creative.getPluginInstance(), () -> createFacebookItemStack(), event -> {
            viewer.closeInventory();
            viewer.sendMessage(messageFacebook);
        });
        addButton(50, Creative.getPluginInstance(), () -> createDiscordItemStack(), event -> {
            viewer.closeInventory();
            viewer.sendMessage(messageDiscord);
        });
        addButton(51, Creative.getPluginInstance(), () -> createYoutubeItemStack(), event -> {
            viewer.closeInventory();
            viewer.sendMessage(messageYoutube);
        });
        addButton(52, Creative.getPluginInstance(), () -> createTwitterItemStack(), event -> {
            viewer.closeInventory();
            viewer.sendMessage(messageTwitter);
        });
        addButton(49, Creative.getPluginInstance(), () -> createWebsiteItemStack(), event -> {
            viewer.closeInventory();
            viewer.sendMessage(messageWebsite);
        });
    }

    private void startUpdatingPlayerInfo(Player player) {
        infoUpdateTask = new BukkitRunnable() {
            @Override
            public void run() {
                addButton(13, createPlayerInfoItemStack(player), event -> { });
            }
        };
        BukkitRunnable task = infoUpdateTask;
        if (task != null) {
            task.runTaskTimerAsynchronously(Creative.getPluginInstance(), 0L, 20L);
        }

        new BukkitRunnable() {
            @Override
            public void run() {
                BukkitRunnable current = infoUpdateTask;
                if (current != null) {
                    current.cancel();
                }
            }
        }.runTaskLaterAsynchronously(Creative.getPluginInstance(), 30 * 20L);
    }

    @Override
    public void onClose(InventoryCloseEvent event) {
        BukkitRunnable current = infoUpdateTask;
        if (current != null) {
            current.cancel();
        }
        infoUpdateTask = null;
        super.close();
    }


    private ItemStack createBlueStainedGlassPaneItemStack() {
    return new ItemBuilder(Material.BLUE_STAINED_GLASS_PANE).name("")
        .build();
    }

    private ItemStack createGradesItemStack() {
    return teteGrades
        .name("Grades", NamedTextColor.DARK_GREEN, TextDecoration.BOLD)
        .lore()
        .newline()
        .append("Cliquez pour afficher les différents grades du serveur.", NamedTextColor.GRAY)
        .buildLore()
        .build(ServiceContainer.get(PlayerProfileService.class));
    }

    private ItemStack createVoteItemStack() {
        return new ItemBuilder(Material.PAPER)
        .name("Votes", NamedTextColor.DARK_GREEN, TextDecoration.BOLD)
        .lore()
        .newline()
        .append("Votez pour le serveur et obtenez des récompenses, notamment des ", NamedTextColor.GRAY)
        .append("lys temporels ", GOLD)
        .append("pour acheter des ", NamedTextColor.GRAY)
        .append("plots supplémentaires ", NamedTextColor.WHITE)
        .append("!", NamedTextColor.GRAY)
        .buildLore()
        .build();
    }

    private ItemStack createPluginsToolsItemStack() {
    ItemLoreBuilder ilb = new ItemLoreBuilder()
        .newline()
        .append(
            "Cliquez pour afficher les différents outils et plugins utilisés sur le serveur pour construire.",
            NamedTextColor.GRAY
        );
    return new ItemBuilder(Material.WOODEN_AXE)
        .name("Outils/Plugins du serveur", NamedTextColor.DARK_PURPLE, TextDecoration.BOLD)
        .lore(ilb.get())
        .build();
    }

    private ItemStack createBuildGuideItemStack() {
    ItemLoreBuilder ilb = new ItemLoreBuilder()
        .newline()
        .append(
            "Cliquez pour recevoir le guide des commandes de build essentielles pour bien démarrer votre construction !",
            NamedTextColor.GRAY
        );
    return new ItemBuilder(Material.BOOK)
        .name("Le Build pour les Nuls", NamedTextColor.RED, TextDecoration.BOLD)
        .lore(ilb.get())
        .build();
    }

    private ItemStack createTPWorldMenuItemStack() {
    return teteTPWorldMenu
        .name("Téléportations dans les mondes", NamedTextColor.BLUE, TextDecoration.BOLD)
        .lore()
        .newline()
        .append(
            "Cliquez pour afficher les différents mondes disponibles et vous y téléporter.",
            NamedTextColor.GRAY
            )
        .buildLore()
        .build(ServiceContainer.get(PlayerProfileService.class));
    }

    public ItemStack createPlayerInfoItemStack(Player player) {
        PlayerRank playerRank = playerRankService.getPlayerRank(player.getUniqueId());
        int totalPlotsWorld100 = playerPlotService.getPlayerTotalPlot(player.getUniqueId(), PlotWorld.WORLD_100);
        int totalPlotsWorld250 = playerPlotService.getPlayerTotalPlot(player.getUniqueId(), PlotWorld.WORLD_250);
        int totalPlotsWorld500 = playerPlotService.getPlayerTotalPlot(player.getUniqueId(), PlotWorld.WORLD_500);
        int totalPlotsWorld1000 = playerPlotService.getPlayerTotalPlot(player.getUniqueId(), PlotWorld.WORLD_1000);
        Duration timePlayed = playerTimePlayedService.getPlayerTimePlayed(player.getUniqueId());
        Gender gender = tPlayerInfoService.get(player.getUniqueId()).getGenre();

        ItemLoreBuilder ilb = new ItemLoreBuilder()
            .newline()
            .append("Pseudo : ", GOLD).append(player.getName(), NamedTextColor.WHITE)
            .newline()
            .append("Genre : ", GOLD)
            .append(
                tPlayerInfoService.get(player.getUniqueId()).getGenre().getName(),
                NamedTextColor.WHITE
            )
            .newline().newline()
            .append("Grade : ", GOLD).append(playerRank.getTitle().getDisplayName(gender).toUpperCase(Locale.ROOT), playerRank.getColor(), TextDecoration.BOLD);

        if (playerRankService.isPrestige(player.getUniqueId())) {
            LocalDateTime expiration = playerRankService.getPrestige(player.getUniqueId());
            ilb = ilb.newline()
                .append("✦ ", NamedTextColor.YELLOW)
                .append("PRESTIGE", GOLD, TextDecoration.BOLD)
                .append(" ✦ ", NamedTextColor.YELLOW)
                .append("fin le ", NamedTextColor.WHITE)
                .append(expiration.format(dateFormatter), GREEN);
        }

        ilb = ilb.newline()
            .append("Temps de jeu global : ", GOLD)
            .newline()
            .append(DurationFormat.formatTime(timePlayed), NamedTextColor.WHITE)
            .newline().newline()
            .append("Nombre de plots Monde 100 : ", GOLD)
            .append(String.valueOf(totalPlotsWorld100), NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Nombre de plots Monde 250 : ", GOLD)
            .append(String.valueOf(totalPlotsWorld250), NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Nombre de plots Monde 500 : ", GOLD)
            .append(String.valueOf(totalPlotsWorld500), NamedTextColor.WHITE, TextDecoration.BOLD)
            .newline()
            .append("Nombre de plots Monde 1000 : ", GOLD)
            .append(String.valueOf(totalPlotsWorld1000), NamedTextColor.WHITE, TextDecoration.BOLD);

        return new ItemBuilder(playerProfileService.getPlayerHead(player.getUniqueId()))
            .name("Informations du joueur", NamedTextColor.YELLOW, TextDecoration.BOLD)
            .lore(ilb.get())
            .build();
    }

    private ItemStack createPlotMenuItemStack() {
    return tetePlotMenu
        .name("Menu des plots", AQUA, TextDecoration.BOLD)
        .lore()
        .newline()
        .append(
            "Fonctionnalité non disponible... pour le moment ;)",
            NamedTextColor.GRAY,
            TextDecoration.ITALIC
        )
        .buildLore()
            .build(playerProfileService);
    }

    private ItemStack createGenreSelectionItemStack() {
    return teteGenre
        .name("Sélection du genre", NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD)
        .lore()
        .newline()
        .append("Cliquez pour sélectionner votre genre.", NamedTextColor.GRAY)
        .buildLore()
            .build(playerProfileService);
    }

    private ItemStack createBoutiqueItemStack() {
    return new ItemBuilder(Material.EMERALD)
        .name("Boutique de Tesseract", GOLD, TextDecoration.BOLD)
        .lore()
        .newline()
        .append("Cliquez pour afficher la boutique de Tesseract.", NamedTextColor.GRAY)
        .buildLore()
        .build();
    }

    private ItemStack createSpecialBlocksItemStack() {
    return new ItemBuilder(Material.LIGHT)
        .name("Blocs spéciaux", NamedTextColor.DARK_AQUA, TextDecoration.BOLD)
        .lore()
        .newline()
        .append(
            "Cliquez pour afficher les différents blocs spéciaux du serveur (hors inventaire).",
            NamedTextColor.GRAY
        )
        .buildLore()
        .build();
    }

    private ItemStack createInstagramItemStack() {
    return teteInstagram
        .name("Instagram", NamedTextColor.LIGHT_PURPLE, TextDecoration.BOLD)
        .lore()
        .newline()
        .append("Cliquez pour obtenir le lien vers notre Instagram.", NamedTextColor.GRAY)
        .buildLore()
            .build(playerProfileService);
    }

    private ItemStack createTiktokItemStack() {
    return teteTiktok
        .name("TikTok", GOLD, TextDecoration.BOLD)
        .lore()
        .newline()
        .append("Cliquez pour obtenir le lien vers notre compte TikTok.", NamedTextColor.GRAY)
        .buildLore()
            .build(playerProfileService);
    }

    private ItemStack createFacebookItemStack() {
    return teteFacebook
        .name("Facebook", NamedTextColor.BLUE, TextDecoration.BOLD)
        .lore()
        .newline()
        .append("Cliquez pour obtenir le lien vers notre page Facebook.", NamedTextColor.GRAY)
        .buildLore()
            .build(playerProfileService);
    }

    private ItemStack createDiscordItemStack() {
    return teteDiscord
        .name("Discord", NamedTextColor.DARK_AQUA, TextDecoration.BOLD)
        .lore()
        .newline()
        .append("Cliquez pour obtenir le lien vers notre Discord.", NamedTextColor.GRAY)
        .buildLore()
            .build(playerProfileService);
    }

    private ItemStack createYoutubeItemStack() {
    return teteYoutube
        .name("YouTube", NamedTextColor.RED, TextDecoration.BOLD)
        .lore()
        .newline()
        .append("Cliquez pour obtenir le lien vers notre chaîne YouTube.", NamedTextColor.GRAY)
        .buildLore()
            .build(playerProfileService);
    }

    private ItemStack createTwitterItemStack() {
    return teteTwitter
        .name("X (Twitter)", AQUA, TextDecoration.BOLD)
        .lore()
        .newline()
        .append("Cliquez pour obtenir le lien vers notre page X (Twitter).", NamedTextColor.GRAY)
        .buildLore()
            .build(playerProfileService);
    }

    private ItemStack createWebsiteItemStack() {
    return teteSiteWeb
        .name("Site Internet", NamedTextColor.YELLOW, TextDecoration.BOLD)
        .lore()
        .newline()
        .append("Cliquez pour obtenir le lien vers notre site internet.", NamedTextColor.GRAY)
        .buildLore()
            .build(playerProfileService);
    }

    }


