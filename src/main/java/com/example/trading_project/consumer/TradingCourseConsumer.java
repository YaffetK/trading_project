
/*
package com.example.trading_project.consumer;

import com.example.trading_project.config.RabbitMQConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
public class TradingCourseConsumer {

  private static final Logger logger = LoggerFactory.getLogger(TradingCourseConsumer.class);

  @RabbitListener(queues = RabbitMQConfig.TRADING_COURSE_QUEUE)
  public void consumeTradingCourseMessage(Message message) {
    String eventId = String.valueOf(message.getMessageProperties().getHeaders().get("eventId"));
    String payload = new String(message.getBody(), StandardCharsets.UTF_8);
    logger.info("Consumed course event id={} payload={}", eventId, payload);
  }

}

*/
