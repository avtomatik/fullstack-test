package org.pillar.demo.controller;

import org.pillar.demo.model.User;
import org.pillar.demo.repository.UserRepository;
import org.pillar.demo.messaging.RabbitConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository repository;
    private final RabbitTemplate rabbitTemplate;

    public UserController(UserRepository repository, RabbitTemplate rabbitTemplate) {
        this.repository = repository;
        this.rabbitTemplate = rabbitTemplate;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        User saved = repository.save(user);
        // Publish message to RabbitMQ
        rabbitTemplate.convertAndSend(RabbitConfig.USER_QUEUE, "User created: " + saved.getName());
        return saved;
    }
}
