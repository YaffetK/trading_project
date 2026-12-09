
/*

package com.example.trading_project.service;

import com.example.trading_project.config.RabbitMQConfig;
import com.example.trading_project.model.CourseEvent;
import com.example.trading_project.repository.CourseEventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class CourseEventPublisher {

    private static final Logger logger = LoggerFactory.getLogger(CourseEventPublisher.class);

    private final CourseEventRepository courseEventRepository;
    private final RabbitTemplate rabbitTemplate;

    public CourseEventPublisher(
            CourseEventRepository courseEventRepository,
            RabbitTemplate rabbitTemplate) {
        this.courseEventRepository = courseEventRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    @Scheduled(fixedDelayString = "${app.events.publisher-delay-ms:5000}")
    public void publishPendingEvents() {
        for (CourseEvent event : courseEventRepository.findTop50ByPublishedAtIsNullOrderByCreatedAtAsc()) {
            try {
                rabbitTemplate.convertAndSend(
                        RabbitMQConfig.TRADING_COURSE_EXCHANGE,
                        RabbitMQConfig.TRADING_COURSE_ROUTING_KEY,
                        event.getPayload(),
                        message -> {
                            message.getMessageProperties().setContentType(MessageProperties.CONTENT_TYPE_JSON);
                            message.getMessageProperties().setHeader("eventId", event.getId());
                            return message;
                        }
                );
                event.markPublished(Instant.now());
                courseEventRepository.save(event);
                logger.info("Published course event id={} type={}", event.getId(), event.getEventType());
            } catch (AmqpException exception) {
                event.incrementPublishAttempts();
                courseEventRepository.save(event);
                logger.error(
                        "Could not publish course event id={}; attempt={}",
                        event.getId(),
                        event.getPublishAttempts(),
                        exception
                );
            }
        }
    }
}

*/
