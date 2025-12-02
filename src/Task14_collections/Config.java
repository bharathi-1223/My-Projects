package Task14_collections;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {
    private Properties config;

    public Config() throws IOException {
        config = new Properties();
        reset();
    }

    public void reset() throws IOException {
        Properties defaults = new Properties();
        Properties tempConfig = new Properties(defaults);

        // Load the main config.properties file
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            tempConfig.load(fis);
        }

        // Load default properties files if specified
        String defaultFilenames = tempConfig.getProperty("default.filenames");
        if (defaultFilenames != null) {
            String[] filenames = defaultFilenames.split(",");
            for (int i = filenames.length - 1; i >= 0; i--) {
                try (FileInputStream fis = new FileInputStream(filenames[i] + ".properties")) {
                    defaults.load(fis);
                }
            }
        }

        // Set the config field to the loaded properties
        config = tempConfig;
    }

    public String get(String key) {
        return config.getProperty(key);
    }

    public void set(String key, String value) {
        config.setProperty(key, value);
    }

    public void save() throws IOException {
        // Save only the properties from the main config file
        Properties toSave = new Properties();
        for (String key : config.stringPropertyNames()) {
            if (!key.equals("default.filenames")) {
                toSave.setProperty(key, config.getProperty(key));
            }
        }
        try (FileOutputStream fos = new FileOutputStream("config.properties")) {
            toSave.store(fos, null);
        }
    }

    public void remove(String key) {
        config.remove(key);
    }

    public static void main(String[] args) {
        try {
            Config config = new Config();
            System.out.println(config.get("key1")); // A
            System.out.println(config.get("key2")); // D
            config.remove("key1");
            System.out.println(config.get("key1")); // B
            config.save();
            System.out.println(config.get("key1")); // B
            config.set("default.filenames", "default2");
            config.save();
            config.reset();
            System.out.println(config.get("key1")); // C
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}



