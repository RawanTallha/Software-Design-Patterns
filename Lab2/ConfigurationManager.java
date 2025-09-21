package Lab2;

import java.util.HashMap;
import java.util.Map;

public class ConfigurationManager {
    private static final ConfigurationManager instance = new ConfigurationManager();
    // private String configurationSettings; // introducing a more complex form
    private Map<String, String> configurationSettings;

    private ConfigurationManager() {
        // private constructor to prevent instantiation
        configurationSettings = new HashMap<>();
        loadConfigurationSettings();
    }

    public static ConfigurationManager getInstance() {
        return instance;
    }

    public String getConfigurationSettings(String key) {
        // return configurationSettings;
        return configurationSettings.get(key);
    }

    private void loadConfigurationSettings() {
        // logic to load configuration settings from a file
        // configurationSettings = "Sample Configuration";
        configurationSettings.put("Theme selection", "Dark mode");
        configurationSettings.put("Language", "eng");
    }

    private void updateConfigurationSettings(String key, String value) {
        // logic to update configuration settings
        configurationSettings.put(key, value);
    }

    public static void main(String[] args) {
        ConfigurationManager configManager1 = ConfigurationManager.getInstance();
        ConfigurationManager configManager2 = ConfigurationManager.getInstance();

        System.out.println("Are both configManager instances the same? " + (configManager1 == configManager2));

        // Retrieve settings
        System.out.println("Default theme: " + configManager1.getConfigurationSettings("Theme selection"));
        System.out.println("Default language: " + configManager1.getConfigurationSettings("Language"));

        // Update a setting
        configManager1.updateConfigurationSettings("Language", "arabic");
        System.out.println("Updated theme from config2: " + configManager2.getConfigurationSettings("Language"));
    }
}
