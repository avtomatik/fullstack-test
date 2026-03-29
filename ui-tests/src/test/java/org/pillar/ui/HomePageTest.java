package org.pillar.ui;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HomePageTest {
    @Test
    void testHomePageContainsUsers() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            Page page = browser.newPage();
            page.navigate("http://localhost:8080/users");
            String content = page.content();
            assertTrue(content.contains("[]") || content.contains("IntegrationUser"));
        }
    }
}
