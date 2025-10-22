package com.mediapp.mediappstaff.config;

import jakarta.persistence.EntityManagerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.init.DataSourceInitializer;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = {
                "com.mediapp.mediappstaff.patient",
                "com.mediapp.mediappstaff.appointment"
        },
        entityManagerFactoryRef = "patientEntityManagerFactory",
        transactionManagerRef = "patientTransactionManager"
)
public class PatientDataSourceConfig {
    private static final Logger logger = LoggerFactory.getLogger(PatientDataSourceConfig.class);

    @Bean
    @ConfigurationProperties("spring.patientdatasource")
    public DataSourceProperties patientDataSourceProperties()
    {
        return new DataSourceProperties();
    }

    @Bean
    public DataSource patientDataSource()
    {
        return patientDataSourceProperties()
                .initializeDataSourceBuilder()
                .build();
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean patientEntityManagerFactory(
            EntityManagerFactoryBuilder builder
    ) {
        // Empty map ensures no Hibernate properties (like ddl-auto) leak in
        Map<String, Object> jpaProperties = new HashMap<>();
        jpaProperties.put("hibernate.hbm2ddl.auto", "none"); // Explicitly override to prevent any schema generation

        return builder
                .dataSource(patientDataSource())
                .packages(
                        "com.mediapp.mediappstaff.patient.model",
                        "com.mediapp.mediappstaff.appointment.model"
                )
                .persistenceUnit("patient")
                .properties(jpaProperties) // <-- This prevents global ddl-auto leaking in
                .build();
    }

    //Should set the schema file
    @Bean
    public DataSourceInitializer patientDataSourceInitializer(@Qualifier("patientDataSource") DataSource dataSource)
    {
        DataSourceInitializer initialiser = new DataSourceInitializer();
        initialiser.setDataSource(dataSource);
        initialiser.setDatabasePopulator(new ResourceDatabasePopulator
                (new ClassPathResource("patient-schema.sql"))
        );
        initialiser.setEnabled(true);
        logger.info("Patient DataSource Initialiser created in patientDataSourceInitializer() in PatientDataSourceConfig");
        logger.info("Initialiser to string: \n" + initialiser.toString());
        return initialiser;
    }

    @Bean
    public PlatformTransactionManager patientTransactionManager(@Qualifier("patientEntityManagerFactory") EntityManagerFactory patientEntityManagerFactory)
    {
        return new JpaTransactionManager(patientEntityManagerFactory);
    }
}