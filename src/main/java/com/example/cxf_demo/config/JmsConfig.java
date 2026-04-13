package com.example.cxf_demo.config;

import jakarta.jms.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.connection.CachingConnectionFactory;
import org.springframework.jms.core.JmsTemplate;

@Configuration
public class JmsConfig {
    @Bean
    public JmsTemplate jmsTemplate(ConnectionFactory connectionFactory) {
        // CachingConnectionFactory критически важен для производительности JmsTemplate
        CachingConnectionFactory cachingFactory = new CachingConnectionFactory(connectionFactory);
        cachingFactory.setSessionCacheSize(10);

        JmsTemplate template = new JmsTemplate(cachingFactory);
        // Устанавливаем таймаут один раз здесь (100 мс)
        template.setReceiveTimeout(100);
        return template;
    }
}
