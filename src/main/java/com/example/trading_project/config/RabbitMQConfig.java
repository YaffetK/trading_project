/*


package com.example.trading_project.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

@Configuration
@EnableScheduling
public class RabbitMQConfig {

    public static final String TRADING_COURSE_EXCHANGE = "trading_course_exchange";
    public static final String TRADING_COURSE_QUEUE = "trading_course_queue";
    public static final String TRADING_COURSE_ROUTING_KEY = "trading_course_routing_key";

    @Bean
    public DirectExchange tradingCourseExchange() {
        return new DirectExchange(TRADING_COURSE_EXCHANGE);
    }

    @Bean
    public Queue tradingCourseQueue() {
        return QueueBuilder.durable(TRADING_COURSE_QUEUE).build();
    }

    @Bean
    public Binding tradingCourseBinding(Queue tradingCourseQueue, DirectExchange tradingCourseExchange) {
        return BindingBuilder.bind(tradingCourseQueue)
                .to(tradingCourseExchange)
                .with(TRADING_COURSE_ROUTING_KEY);
    }
}


*/
