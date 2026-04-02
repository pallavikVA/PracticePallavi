package Webdrivermanagement;


import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
	



private static Properties properties;

public static void loadProperties() {
    try {
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        properties = new Properties();
        properties.load(fis);
    } catch (IOException e) {
        System.out.println("Failed to load config.properties file!");
        e.printStackTrace();
    }
}

public static String getProperty(String key) {
    if (properties == null) {
        loadProperties();
    }
    return properties.getProperty(key);
}

}