// Usage: java TestParser json my-tests.json

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TestParser {

    public static void main(String[] args) throws IOException {
        boolean writeJson = args.length > 0 && args[0].equalsIgnoreCase("json");
        Path outputPath = args.length > 1 ? Path.of(args[1]) : Path.of("output.json");

        Path baseDir = Path.of("").toAbsolutePath().getParent().getParent();
        Path filePath = baseDir.resolve("vendor/autotests/test.xml");

        Pattern pattern = Pattern.compile(
                "<class\\s+name=\"([^\"]+)\"\\s*/>\\s*<!--\\s*Тест\\s*-\\s*(\\d+)\\s*-->"
        );

        Map<Integer, String> testsNumbered = new TreeMap<>();

        for (String line : Files.readAllLines(filePath)) {
            Matcher matcher = pattern.matcher(line.trim());
            if (matcher.find()) {
                String className = matcher.group(1);
                int number = Integer.parseInt(matcher.group(2));
                testsNumbered.put(number, className);
            }
        }

        if (writeJson) {
            writeJson(testsNumbered, outputPath);
        } else {
            printToStdout(testsNumbered);
        }
    }

    private static void writeJson(Map<Integer, String> data, Path outputPath) throws IOException {
        ObjectMapper mapper = new ObjectMapper()
                .enable(SerializationFeature.INDENT_OUTPUT);

        mapper.writeValue(outputPath.toFile(), data);
        System.out.println("Written to " + outputPath.toAbsolutePath());
    }

    private static void printToStdout(Map<Integer, String> data) {
        data.forEach((key, value) ->
                System.out.println(key + " -> " + value)
        );
    }
}
