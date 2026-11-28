package com.myapp;

import com.myapp.config.AsyncSyncConfiguration;
import com.myapp.config.EmbeddedSQL;
import com.myapp.config.TestSecurityConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(
    classes = {
        TechWorldApp.class,
        AsyncSyncConfiguration.class,
        TestSecurityConfiguration.class,
        com.myapp.config.JacksonHibernateConfiguration.class,
    }
)
@EmbeddedSQL
public @interface IntegrationTest {}
