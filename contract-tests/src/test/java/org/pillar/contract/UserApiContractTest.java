package org.pillar.contract;

import au.com.dius.pact.consumer.dsl.PactDslWithProvider;
import au.com.dius.pact.consumer.junit5.PactConsumerTestExt;
import au.com.dius.pact.core.model.annotations.Pact;
import au.com.dius.pact.core.model.RequestResponsePact;
import org.junit.jupiter.api.extension.ExtendWith;
import java.util.HashMap;
import java.util.Map;

@ExtendWith(PactConsumerTestExt.class)
public class UserApiContractTest {

    @Pact(consumer = "user-client", provider = "user-service")
    public RequestResponsePact createPact(PactDslWithProvider builder) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");

        return builder
                .uponReceiving("A request to create a user")
                .path("/users")
                .method("POST")
                .willRespondWith()
                .status(200)
                .headers(headers)
                .body("{\"name\": \"Alice\"}")
                .toPact();
    }
}