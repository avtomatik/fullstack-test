import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TestParser {

    public static void main(String[] args) throws IOException {
        Path baseDir = Path.of("").toAbsolutePath().getParent().getParent();
        Path filePath = baseDir.resolve("vendor/autotests/test.xml");

        // Fixed regex
        Pattern pattern = Pattern.compile(
                "<class name=\"([^\"]+)\"/>\\s*<!--Тест - (\\d+)-->"
        );

        // Pattern pattern = Pattern.compile(
        //     "<class\\s+name=\"([^\"]+)\"\\s*/>\\s*<!--\\s*Тест\\s*-\\s*(\\d+)\\s*-->"
        // );

        Map<Integer, String> testsNumbered = new TreeMap<>();

        for (String line : Files.readAllLines(filePath)) {
            line = line.trim();
            Matcher matcher = pattern.matcher(line);

            if (matcher.find()) {
                String className = matcher.group(1);
                int number = Integer.parseInt(matcher.group(2));
                testsNumbered.put(number, className);
            }
        }

        System.out.println(testsNumbered);
    }
}
