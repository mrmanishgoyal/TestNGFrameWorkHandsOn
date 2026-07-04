package com.testngpractice.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private Properties prop;

    public ConfigReader() {

        prop = new Properties();

        try {
            FileInputStream fis =
                new FileInputStream(
                    "src/test/resources/config.properties");

            prop.load(fis);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getProperty(String key) {
        return prop.getProperty(key);
    }

  
}