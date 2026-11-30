package onl.tesseract.creative;

import jakarta.persistence.EntityManagerFactory;
import org.bukkit.Bukkit;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.util.Properties;

@SpringBootApplication(scanBasePackages = {"onl.tesseract.creative"})
@EnableJpaRepositories(
    value = "onl.tesseract.creative.repository.hibernate",
    entityManagerFactoryRef = "creativeEntityManagerFactory",
    transactionManagerRef = "creativeTransactionManager")
@EnableScheduling
public class CreativeSpringApp {

    @Bean
    public Config creativeConfig() {
        return Config.getInstance();
    }

    @Bean(name = {"creativeDataSource"})
    @Primary
    public DataSource creativeDataSource(Config config) {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://" + config.getCreativeDbHost() + ":" + config.getCreativeDbPort() + "/" + config.getCreativeDbDatabase());
        dataSource.setUsername(config.getCreativeDbUsername());
        dataSource.setPassword(config.getCreativeDbPassword());
        return dataSource;
    }

    @Bean(name = {"creativeEntityManagerFactory"})
    @Primary
    public LocalContainerEntityManagerFactoryBean creativeEntityManagerFactory(
        @Qualifier("creativeDataSource") DataSource ds
    ) {
        LocalContainerEntityManagerFactoryBean build = new LocalContainerEntityManagerFactoryBean();
        build.setDataSource(ds);
        build.setPackagesToScan("onl.tesseract.creative.repository.hibernate");
        build.setPersistenceUnitName("default");
        build.setEntityManagerInterface(null);
        build.setEntityManagerFactoryInterface(EntityManagerFactory.class);
        build.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        Properties jpaProperties = new Properties();
        jpaProperties.setProperty("hibernate.hbm2ddl.auto", "update");
        jpaProperties.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
        jpaProperties.setProperty("spring.jpa.show-sql", "false");
        jpaProperties.setProperty("hibernate.show_sql", "false");
        jpaProperties.setProperty("logging.level.org.hibernate.SQL", "DEBUG");
        jpaProperties.setProperty("logging.level.org.hibernate.type.descriptor.sql.BasicBinder", "TRACE");
        jpaProperties.setProperty(
            "hibernate.cache.region.factory_class",
            "org.hibernate.cache.jcache.JCacheRegionFactory");
        jpaProperties.setProperty("hibernate.generate_statistics", "false");
        jpaProperties.setProperty("hibernate.cache.use_second_level_cache", "true");
        jpaProperties.setProperty("hibernate.cache.use_query_cache", "true");
        build.setJpaProperties(jpaProperties);
        return build;
    }

    @Bean(name = {"creativeTransactionManager"})
    @Primary
    public PlatformTransactionManager creativeTransactionManager(
        @Qualifier("creativeEntityManagerFactory") EntityManagerFactory entityManagerFactory
    ) {
        return new JpaTransactionManager(entityManagerFactory);
    }

    @Bean(name = {"bukkitScheduler"})
    public TaskScheduler bukkitScheduler() {
        return new BukkitTaskScheduler(Creative.getPluginInstance(), Bukkit.getScheduler());
    }

}
