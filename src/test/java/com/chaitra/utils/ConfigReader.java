package com.chaitra.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {

        try (InputStream input =
                     ConfigReader.class
                             .getClassLoader()
                             .getResourceAsStream("config.properties")) {

            properties.load(input);

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

public static String getProperty(String key) {
    String value = properties.getProperty(key);

    if (value == null || value.isBlank()) {
        throw new IllegalArgumentException(
                "Property '" + key + "' is missing or empty in config.properties");
    }

    return value;
}
}