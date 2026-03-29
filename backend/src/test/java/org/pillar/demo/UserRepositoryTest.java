package org.pillar.demo;

import org.pillar.demo.model.User;
import org.pillar.demo.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository repository;

    @Test
    void testSaveAndFind() {
        User user = new User("Alice");
        repository.save(user);
        assertEquals(1, repository.findAll().size());
        assertEquals("Alice", repository.findAll().get(0).getName());
    }
}
