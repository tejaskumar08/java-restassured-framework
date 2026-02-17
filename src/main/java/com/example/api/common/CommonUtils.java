
    package com.example.api.common;

    import java.io.IOException;
    import java.io.InputStream;
    import java.nio.charset.StandardCharsets;
    import java.nio.file.Files;
    import java.nio.file.Paths;
    import java.util.ArrayList;
    import java.util.List;
    import java.util.Properties;

    public class CommonUtils {
        public static Properties loadProperties(String resourceName) {
            Properties props = new Properties();
            try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream(resourceName)) {
                if (in != null) {
                    props.load(in);
                } else {
                    throw new RuntimeException("Could not load properties resource: " + resourceName);
                }
            } catch (IOException e) {
                throw new RuntimeException("Failed to load properties: " + resourceName, e);
            }
            return props;
        }

        public static List<String[]> readCsvLines(String resourcePath) {
            try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream(resourcePath)) {
                if (in == null) throw new RuntimeException("CSV not found: " + resourcePath);
                String content = new String(in.readAllBytes(), StandardCharsets.UTF_8);
                List<String[]> rows = new ArrayList<>();
                for (String line : content.split(" ")) {
                    String trimmed = line.trim();
                    if (trimmed.isEmpty() || trimmed.startsWith("#")) continue;
                    rows.add(trimmed.split(","));
                }
                return rows;
            } catch (IOException e) {
                throw new RuntimeException("Failed to read CSV: " + resourcePath, e);
            }
        }
    }
