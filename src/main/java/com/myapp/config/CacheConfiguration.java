package com.myapp.config;

import java.time.Duration;
import org.ehcache.config.builders.*;
import org.ehcache.jsr107.Eh107Configuration;
import org.hibernate.cache.jcache.ConfigSettings;
import org.springframework.boot.cache.autoconfigure.JCacheManagerCustomizer;
import org.springframework.boot.hibernate.autoconfigure.HibernatePropertiesCustomizer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tech.jhipster.config.JHipsterProperties;

@Configuration
@EnableCaching
public class CacheConfiguration {

    private final javax.cache.configuration.Configuration<Object, Object> jcacheConfiguration;

    public CacheConfiguration(JHipsterProperties jHipsterProperties) {
        var ehcache = jHipsterProperties.getCache().getEhcache();

        jcacheConfiguration = Eh107Configuration.fromEhcacheCacheConfiguration(
            CacheConfigurationBuilder.newCacheConfigurationBuilder(
                Object.class,
                Object.class,
                ResourcePoolsBuilder.heap(ehcache.getMaxEntries())
            )
                .withExpiry(ExpiryPolicyBuilder.timeToLiveExpiration(Duration.ofSeconds(ehcache.getTimeToLiveSeconds())))
                .build()
        );
    }

    @Bean
    public HibernatePropertiesCustomizer hibernatePropertiesCustomizer(javax.cache.CacheManager cacheManager) {
        return hibernateProperties -> hibernateProperties.put(ConfigSettings.CACHE_MANAGER, cacheManager);
    }

    @Bean
    public JCacheManagerCustomizer cacheManagerCustomizer() {
        return cm -> {
            createCache(cm, com.myapp.repository.UserRepository.USERS_BY_LOGIN_CACHE);
            createCache(cm, com.myapp.repository.UserRepository.USERS_BY_EMAIL_CACHE);
            createCache(cm, com.myapp.domain.User.class.getName());
            createCache(cm, com.myapp.domain.Authority.class.getName());
            createCache(cm, com.myapp.domain.User.class.getName() + ".authorities");
            createCache(cm, com.myapp.domain.Cliente.class.getName());
            createCache(cm, com.myapp.domain.Cliente.class.getName() + ".ventases");
            createCache(cm, com.myapp.domain.Proveedor.class.getName());
            createCache(cm, com.myapp.domain.Proveedor.class.getName() + ".productoses");
            createCache(cm, com.myapp.domain.Proveedor.class.getName() + ".comprases");
            createCache(cm, com.myapp.domain.Producto.class.getName());
            createCache(cm, com.myapp.domain.Producto.class.getName() + ".detalleComprases");
            createCache(cm, com.myapp.domain.Producto.class.getName() + ".detalleVentases");
            createCache(cm, com.myapp.domain.Venta.class.getName());
            createCache(cm, com.myapp.domain.Venta.class.getName() + ".detalleses");
            createCache(cm, com.myapp.domain.DetalleVenta.class.getName());
            createCache(cm, com.myapp.domain.Compra.class.getName());
            createCache(cm, com.myapp.domain.Compra.class.getName() + ".detalleses");
            createCache(cm, com.myapp.domain.DetalleCompra.class.getName());
            // jhipster-needle-ehcache-add-entry
        };
    }

    private void createCache(javax.cache.CacheManager cm, String cacheName) {
        javax.cache.Cache<Object, Object> cache = cm.getCache(cacheName);
        if (cache != null) {
            cache.clear();
        } else {
            cm.createCache(cacheName, jcacheConfiguration);
        }
    }
}
