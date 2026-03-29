package org.pillar.demo;

import org.pillar.demo.model.User;
import org.pillar.demo.repository.UserRepository;
import org.pillar.demo.messaging.RabbitConfig;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.testcontainers.containers.RabbitMQContainer;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.springframework.http.MediaType;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
class UserIntegrationTest {

    @LocalServerPort
    private int port;

    @org.springframework.beans.factory.annotation.Autowired
    private UserRepository repository;

    @org.springframework.beans.factory.annotation.Autowired
    private RabbitTemplate rabbitTemplate;

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @Container
    static RabbitMQContainer rabbitMQ = new RabbitMQContainer("rabbitmq:3.11-management");

    @Test
    void testUserCreationFlow() {
        String json = "{ \"name\": \"IntegrationUser\" }";
        given()
                .port(port)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(json)
                .when()
                .post("/users")
                .then()
                .statusCode(200);

        // DB check
        assertEquals(1, repository.findAll().size());
        assertEquals("IntegrationUser", repository.findAll().get(0).getName());

        // RabbitMQ check
        String message = (String) rabbitTemplate.receiveAndConvert(RabbitConfig.USER_QUEUE, 5000);
        assertEquals("User created: IntegrationUser", message);
    }
}
