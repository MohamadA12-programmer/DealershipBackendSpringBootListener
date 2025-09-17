package com.example.demo.Config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQCarConfig {
    public static final String CAR_QUEUE = "car.queue";
    public static final String CAR_EXCHANGE = "car.exchange";
    public static final String CAR_ROUTING_KEY = "car.routingKey";

    @Bean
    public Queue carQueue() {
        return new Queue(CAR_QUEUE, true);
    }

    @Bean
    public TopicExchange carExchange() {
        return new TopicExchange(CAR_EXCHANGE);
    }

    @Bean(name = "carBinding")
    public Binding carbinding(Queue carQueue, TopicExchange carExchange) {
        return BindingBuilder.bind(carQueue).to(carExchange).with(CAR_ROUTING_KEY);
    }

    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(jackson2JsonMessageConverter());
        return template;
    }



    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(ConnectionFactory connectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);

        // IMPORTANT: set the message converter here
        factory.setMessageConverter(jackson2JsonMessageConverter());

        // concurrency
        factory.setConcurrentConsumers(3);// Three Concurrent consumers
        factory.setMaxConcurrentConsumers(10);// can get up to ten consumers

        return factory;
    }

}
