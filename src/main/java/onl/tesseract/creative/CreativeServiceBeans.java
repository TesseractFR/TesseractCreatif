package onl.tesseract.creative;

import onl.tesseract.core.afk.AfkManager;
import onl.tesseract.core.boutique.BoutiqueService;
import onl.tesseract.core.persistence.hibernate.boutique.TPlayerInfoService;
import onl.tesseract.core.title.TitleService;
import onl.tesseract.lib.chat.ChatEntryService;
import onl.tesseract.lib.equipment.EquipmentService;
import onl.tesseract.lib.event.EventService;
import onl.tesseract.lib.menu.MenuService;
import onl.tesseract.lib.persistantcontainer.NamedspacedKeyProvider;
import onl.tesseract.lib.profile.PlayerProfileService;
import onl.tesseract.lib.service.ServiceContainer;
import onl.tesseract.lib.task.TaskScheduler;
import org.bukkit.plugin.Plugin;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CreativeServiceBeans {

    @Bean
    public NamedspacedKeyProvider namedSpacedKeyProvider() {
        return ServiceContainer.get(NamedspacedKeyProvider.class);
    }

    @Bean
    public EventService eventService() {
        return ServiceContainer.get(EventService.class);
    }

    @Bean
    public ChatEntryService chatEntryService() {
        return ServiceContainer.get(ChatEntryService.class);
    }

    @Bean
    public EquipmentService equipmentService() {
        return ServiceContainer.get(EquipmentService.class);
    }

    @Bean
    public MenuService menuService() {
        return ServiceContainer.get(MenuService.class);
    }

    @Bean
    public PlayerProfileService playerProfileService() {
        return ServiceContainer.get(PlayerProfileService.class);
    }

    @Bean
    public TPlayerInfoService playerInfoService() {
        return ServiceContainer.get(TPlayerInfoService.class);
    }

    @Bean
    public TitleService titleService() {
        return ServiceContainer.get(TitleService.class);
    }

    @Bean
    public TaskScheduler taskService() {
        return ServiceContainer.get(TaskScheduler.class);
    }

    @Bean
    public BoutiqueService boutiqueService() {
        return ServiceContainer.get(BoutiqueService.class);
    }

    @Bean
    public AfkManager afkManager() {
        return ServiceContainer.get(AfkManager.class);
    }

    @Bean
    public Plugin plugin() {
        return Creative.getPluginInstance();
    }
}
