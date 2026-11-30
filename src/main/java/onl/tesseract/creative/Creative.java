package onl.tesseract.creative;

import net.milkbowl.vault.permission.Permission;
import onl.tesseract.commandBuilder.CommandContext;
import onl.tesseract.core.vote.VoteMenu;
import onl.tesseract.creative.controller.command.staff.StaffCommand;
import onl.tesseract.creative.controller.menu.CreativeVoteRewardMenu;
import onl.tesseract.lib.TesseractLib;
import onl.tesseract.lib.chat.tag.Tag;
import org.bukkit.event.Listener;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.PropertiesPropertySource;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Map;
import java.util.Properties;

public class Creative extends JavaPlugin implements Listener {

    private static Creative pluginInstance;

    private Permission permissions = null;
    private ApplicationContext springContext;

    /**
     * Instance du plugin, initialisée dans {@link #onEnable()}.
     */
    public static Creative getPluginInstance() {
        if (pluginInstance == null) {
            throw new IllegalStateException("PLUGIN_INSTANCE has not been initialized");
        }
        return pluginInstance;
    }

    public Permission getPermissions() {
        return permissions;
    }

    public ApplicationContext getSpringContext() {
        if (springContext == null) {
            throw new IllegalStateException("springContext has not been initialized");
        }
        return springContext;
    }

    public void setSpringContext(ApplicationContext springContext) {
        this.springContext = springContext;
    }

    @Override
    public void onEnable() {
        pluginInstance = this;
        initSpring();

        registerCommands();
        registerListeners();
        registerTags();

        // Plugin startup logic
        if (!setupPermissions()) {
            System.err.println("Could not setup permissions");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        VoteMenu.Companion.setRewardMenuClass(CreativeVoteRewardMenu.class);
    }

    private void initSpring() {
        ClassLoader pluginClassLoader = getClassLoader();
        CompoundClassLoader classLoader = new CompoundClassLoader(
            Arrays.asList(pluginClassLoader, pluginClassLoader.getParent(), TesseractLib.class.getClassLoader()),
            pluginClassLoader.getParent());
        DefaultResourceLoader resourceLoader = new DefaultResourceLoader(classLoader);
        Thread.currentThread().setContextClassLoader(classLoader);
        SpringApplication app = new SpringApplication(resourceLoader, CreativeSpringApp.class);
        app.setDefaultProperties(Map.of("spring.config.location", "classpath:/application.properties"));
        app.addInitializers((ConfigurableApplicationContext applicationContext) -> {
            ConfigurableEnvironment env = applicationContext.getEnvironment();
            Resource resource = resourceLoader.getResource("application.properties");
            Properties props = new Properties();
            try (InputStream inputStream = resource.getInputStream()) {
                props.load(inputStream);
            } catch (IOException e) {
                throw sneakyThrow(e);
            }
            env.getPropertySources().addFirst(new PropertiesPropertySource("customProperties", props));
        });
        this.springContext = app.run();
    }

    public void registerCommands() {
        CreativeCommandInstanceProvider provider = getSpringContext().getBean(CreativeCommandInstanceProvider.class);
        new StaffCommand(provider).register(this, "staff");
        getSpringContext().getBeansOfType(CommandContext.class)
                .forEach((name, bean) -> bean.register(this, bean.getCommandDefinition().getName()));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public void registerTags() {
        getSpringContext().getBeansOfType(Tag.class)
                .forEach((name, tag) -> Tag.registerTag(tag));
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    private boolean setupPermissions() {
        RegisteredServiceProvider<Permission> rsp = getServer().getServicesManager().getRegistration(Permission.class);
        if (rsp == null) return false;
        permissions = rsp.getProvider();
        return true;
    }

    private void registerListeners() {
        getSpringContext().getBeansOfType(Listener.class)
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue().getClass().getName().contains("onl.tesseract.creative"))
                .forEach(entry -> this.getServer().getPluginManager().registerEvents(entry.getValue(), this));
    }

    /**
     * Relance une exception vérifiée sans l'encapsuler (comportement identique à Kotlin, qui n'a pas d'exceptions vérifiées).
     */
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException sneakyThrow(Throwable throwable) throws E {
        throw (E) throwable;
    }
}
