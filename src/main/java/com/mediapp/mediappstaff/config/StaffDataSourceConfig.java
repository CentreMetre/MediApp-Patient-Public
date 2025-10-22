package com.mediapp.mediappstaff.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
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
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.mediapp.mediappstaff.staff",
        entityManagerFactoryRef = "staffEntityManagerFactory",
        transactionManagerRef = "staffTransactionManager"
)
public class StaffDataSourceConfig
{
    @Bean
    @Primary
    @ConfigurationProperties("spring.datasource")
    public DataSourceProperties staffDataSourceProperties()
    {
        return new DataSourceProperties();
    }


    @Bean
    @Primary
    public DataSource staffDataSource()
    {
        return staffDataSourceProperties().initializeDataSourceBuilder().build();
    }

    @Bean
    @Primary
    public LocalContainerEntityManagerFactoryBean staffEntityManagerFactory(
            EntityManagerFactoryBuilder builder) {
        return builder
                .dataSource(staffDataSource())
                .packages("com.mediapp.mediappstaff.staff.model")
                .persistenceUnit("staff")
                .build();
    }

    @Bean
    @Primary
    public PlatformTransactionManager staffTransactionManager(
            @Qualifier("staffEntityManagerFactory") EntityManagerFactory staffEntityManagerFactory) {
        return new JpaTransactionManager(staffEntityManagerFactory);
    }
}
