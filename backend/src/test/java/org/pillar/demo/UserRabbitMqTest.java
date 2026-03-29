package org.pillar.demo;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.testcontainers.containers.RabbitMQContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest
@Testcontainers
class UserRabbitMqTest {

    @Container
    static RabbitMQContainer rabbitMQ = new RabbitMQContainer("rabbitmq:3.11-management");

    @Test
    void testRabbitMq(RabbitTemplate rabbitTemplate) {
        rabbitTemplate.convertAndSend("user.queue", "Hello Rabbit!");
        // listener will print to console
    }
}
