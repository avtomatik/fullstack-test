package org.pillar.demo.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class UserEventListener {

    @RabbitListener(queues = "user.queue")
    public void receive(String message) {
        System.out.println("Received from RabbitMQ: " + message);
    }
}
