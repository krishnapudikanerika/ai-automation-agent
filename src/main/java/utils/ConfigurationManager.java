package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigurationManager {

    private static Properties properties;

    static {

        try {

            properties =
                    new Properties();

            String env =
                    System.getProperty(
                            "env",
                            "qa");

            InputStream input =
                    ConfigurationManager.class
                            .getClassLoader()
                            .getResourceAsStream(
                                    "environments/"
                                            + env
                                            + ".properties");

            properties.load(input);

        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }

    public static String get(
            String key) {

        return properties.getProperty(
                key);
    }
}