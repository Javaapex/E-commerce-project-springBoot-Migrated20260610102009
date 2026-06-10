package com.jtspringproject.JtSpringProject;

.jtspringproject.JtSpringProject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class HibernateConfigurationTest {

    @Mock
    private Properties hibernateProperties;

    @Mock
    private DriverManagerDataSource dataSource;

    @InjectMocks
    private HibernateConfiguration hibernateConfiguration;

    @BeforeEach
    public void setup() {
        when(hibernateProperties.put("hibernate.dialect", "dialect")).thenReturn(hibernateProperties);
        when(hibernateProperties.put("hibernate.show_sql", "show_sql")).thenReturn(hibernateProperties);
        when(hibernateProperties.put("hibernate.hbm2ddl.auto", "hbm2ddl_auto")).thenReturn(hibernateProperties);
        when(hibernateConfiguration.DRIVER).thenReturn("driver");
        when(hibernateConfiguration.PASSWORD).thenReturn("password");
        when(hibernateConfiguration.URL).thenReturn("url");
        when(hibernateConfiguration.USERNAME).thenReturn("username");
        when(hibernateConfiguration.DIALECT).thenReturn("dialect");
        when(hibernateConfiguration.SHOW_SQL).thenReturn("show_sql");
        when(hibernateConfiguration.HBM2DDL_AUTO).thenReturn("hbm2ddl_auto");
        when(hibernateConfiguration.PACKAGES_TO_SCAN).thenReturn("packagesToScan");
    }

    @Test
    public void testDataSource() {
        // Test normal case
        assertThat(hibernateConfiguration.dataSource()).isNotNull();
        assertThat(hibernateConfiguration.dataSource().getDriverClassName()).isEqualTo("driver");
        assertThat(hibernateConfiguration.dataSource().getUrl()).isEqualTo("url");
        assertThat(hibernateConfiguration.dataSource().getUsername()).isEqualTo("username");
        assertThat(hibernateConfiguration.dataSource().getPassword()).isEqualTo("password");

        // Test null inputs
        when(hibernateConfiguration.DRIVER).thenReturn(null);
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.dataSource());

        // Test empty inputs
        when(hibernateConfiguration.DRIVER).thenReturn("");
        assertThrows(IllegalArgumentException.class, () -> hibernateConfiguration.dataSource());
    }

    @Test
    public void testSessionFactory() {
        // Test normal case
        assertThat(hibernateConfiguration.sessionFactory()).isNotNull();
        assertThat(hibernateConfiguration.sessionFactory().getPackagesToScan()).isEqualTo("packagesToScan");
        assertThat(hibernateConfiguration.sessionFactory().getHibernateProperties().getProperty("hibernate.dialect")).isEqualTo("dialect");
        assertThat(hibernateConfiguration.sessionFactory().getHibernateProperties().getProperty("hibernate.show_sql")).isEqualTo("show_sql");
        assertThat(hibernateConfiguration.sessionFactory().getHibernateProperties().getProperty("hibernate.hbm2ddl.auto")).isEqualTo("hbm2ddl_auto");

        // Test null inputs
        when(hibernateConfiguration.PACKAGES_TO_SCAN).thenReturn(null);
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.sessionFactory());

        // Test empty inputs
        when(hibernateConfiguration.PACKAGES_TO_SCAN).thenReturn("");
        assertThrows(IllegalArgumentException.class, () -> hibernateConfiguration.sessionFactory());
    }

    @Test
    public void testTransactionManager() {
        // Test normal case
        assertThat(hibernateConfiguration.transactionManager()).isNotNull();
        assertThat(hibernateConfiguration.transactionManager().getSessionFactory()).isSameAs(hibernateConfiguration.sessionFactory().getObject());

        // Test null inputs
        when(hibernateConfiguration.sessionFactory()).thenReturn(null);
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.transactionManager());
    }
}