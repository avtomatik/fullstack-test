package org.pillar.demo.messaging;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.Queue;

@Configuration
public class RabbitConfig {
    public static final String USER_QUEUE = "user.queue";

    @Bean
    public Queue userQueue() {
        return new Queue(USER_QUEUE, false);
    }
}
