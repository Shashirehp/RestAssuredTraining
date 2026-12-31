package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = loadProperties();

    private static Properties loadProperties() {

        Properties props = new Properties();

        try (InputStream file =
                     ConfigReader.class.getClassLoader()
                             .getResourceAsStream("config.properties")) {

            if (file == null) {
                throw new RuntimeException(
                        "config.properties not found"
                );
            }

            props.load(file);

        } catch (IOException e) {
            throw new RuntimeException(
                    "Unable to load config.properties", e
            );
        }

        return props;
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
