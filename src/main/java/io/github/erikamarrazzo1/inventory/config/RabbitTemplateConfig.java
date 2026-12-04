package io.github.erikamarrazzo1.inventory.config;

import org.springframework.amqp.core.AcknowledgeMode;
import org.springframework.amqp.rabbit.config.RetryInterceptorBuilder;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.backoff.ExponentialBackOffPolicy;
import org.springframework.retry.policy.SimpleRetryPolicy;
import org.springframework.retry.support.RetryTemplate;

@Configuration
public class RabbitTemplateConfig {

    public static final int RETRY_MAX_ATTEMPTS = 3;
    public static final long BACKOFF_RETRY_INITIAL_INTERVAL = 1000; // 60000
    public static final double BACKOFF_RETRY_MULTIPLIER_INTERVAL = 2.0;
    public static final long BACKOFF_RETRY_MAX_INTERVAL = 10000; // 300000

    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(ConnectionFactory connectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(jackson2JsonMessageConverter());

        factory.setAdviceChain(RetryInterceptorBuilder
                .stateless()
                .maxAttempts(RETRY_MAX_ATTEMPTS)
                .backOffOptions(BACKOFF_RETRY_INITIAL_INTERVAL, BACKOFF_RETRY_MULTIPLIER_INTERVAL, BACKOFF_RETRY_MAX_INTERVAL)
                .build());

        factory.setAcknowledgeMode(AcknowledgeMode.AUTO);
        factory.setDefaultRequeueRejected(false);

        // setting message processing to one at a time to avoid concurrent processing
        factory.setConcurrentConsumers(1);
        factory.setMaxConcurrentConsumers(1);
        factory.setPrefetchCount(1);

        return factory;
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jackson2JsonMessageConverter());

        RetryTemplate retryTemplate = new RetryTemplate();
        defineRetryPolicy(retryTemplate);
        defineBackOffPolicy(retryTemplate);

        rabbitTemplate.setRetryTemplate(retryTemplate);

        return rabbitTemplate;
    }

    private void defineRetryPolicy(RetryTemplate retryTemplate) {
        SimpleRetryPolicy retryPolicy = new SimpleRetryPolicy();
        retryPolicy.setMaxAttempts(RETRY_MAX_ATTEMPTS);
        retryTemplate.setRetryPolicy(retryPolicy);
    }

    private void defineBackOffPolicy(RetryTemplate retryTemplate) {
        ExponentialBackOffPolicy backOffPolicy = new ExponentialBackOffPolicy();
        backOffPolicy.setInitialInterval(BACKOFF_RETRY_INITIAL_INTERVAL);
        backOffPolicy.setMultiplier(BACKOFF_RETRY_MULTIPLIER_INTERVAL);
        backOffPolicy.setMaxInterval(BACKOFF_RETRY_MAX_INTERVAL);
        retryTemplate.setBackOffPolicy(backOffPolicy);
    }

}

