package magen.clean.config;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
@EnableJpaRepositories(transactionManagerRef = "entityTransactionMagenMs", entityManagerFactoryRef = "entityFactoryMagenMs", basePackages = {
        "${database.datasource.package}" + ".repository.magenms" })
public class DbMagenmsConfig {

    @Value("${database.datasource.package}")
    private String packageDs;

    @Bean(name = "databaseMagenMsProperties")
    @Primary
    @ConfigurationProperties(prefix = "database.magenms")
    public DataSourceProperties databaseMagenMsProperties() {
        return new DataSourceProperties();
    }

    @Bean(name = "dataSourceMagenMs")
    @Primary
    @ConfigurationProperties(prefix = "database.magenms.hikari")
    public DataSource dataSourceMagenMs(@Qualifier("databaseMagenMsProperties") DataSourceProperties databaseMagenMsProperties) {
        return databaseMagenMsProperties
                .initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Primary
    @Bean(name = "entityFactoryMagenMs")
    public LocalContainerEntityManagerFactoryBean entityManagerFactoryBeanMagenMs(EntityManagerFactoryBuilder builder,
    		@Qualifier("dataSourceMagenMs") DataSource dataSourceMagenMs) {
        return builder
                .dataSource(dataSourceMagenMs)
                .packages(packageDs + ".entity.magenms")
                .persistenceUnit("magenms")
                .build();
    }

    @Primary
    @Bean(name = "entityTransactionMagenMs")
    public PlatformTransactionManager entityTransactionManagerMagenMs(@Qualifier("entityFactoryMagenMs")
    	EntityManagerFactory factoryMagenMs) {
        return new JpaTransactionManager(factoryMagenMs);
    }
}
