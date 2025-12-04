package configreader24;

import java.io.*;
import java.util.Properties;

/**
 * 配置文件读取器
 * 使用Properties类读取和解析.properties配置文件
 */
public class ConfigReader {
    private Properties properties;
    private String configFile;
    
    public ConfigReader(String configFile) {
        this.configFile = configFile;
        this.properties = new Properties();
    }
    
    /**
     * 加载配置文件
     */
    public void loadConfig() throws IOException {
        try (InputStream input = new FileInputStream(configFile)) {
            properties.load(input);
            System.out.println("✓ 配置文件加载成功: " + configFile);
        }
    }
    
    /**
     * 获取字符串配置
     */
    public String getString(String key) {
        return properties.getProperty(key);
    }
    
    /**
     * 获取字符串配置（带默认值）
     */
    public String getString(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
    
    /**
     * 获取整数配置
     */
    public int getInt(String key) {
        String value = properties.getProperty(key);
        return value != null ? Integer.parseInt(value) : 0;
    }
    
    /**
     * 获取整数配置（带默认值）
     */
    public int getInt(String key, int defaultValue) {
        String value = properties.getProperty(key);
        return value != null ? Integer.parseInt(value) : defaultValue;
    }
    
    /**
     * 获取布尔配置
     */
    public boolean getBoolean(String key) {
        String value = properties.getProperty(key);
        return value != null && Boolean.parseBoolean(value);
    }
    
    /**
     * 获取布尔配置（带默认值）
     */
    public boolean getBoolean(String key, boolean defaultValue) {
        String value = properties.getProperty(key);
        return value != null ? Boolean.parseBoolean(value) : defaultValue;
    }
    
    /**
     * 显示所有配置
     */
    public void displayAll() {
        System.out.println("\n========== 所有配置项 ==========");
        properties.forEach((key, value) -> 
            System.out.println(key + " = " + value)
        );
        System.out.println("================================\n");
    }
    
    /**
     * 保存配置到文件
     */
    public void saveConfig(String outputFile) throws IOException {
        try (OutputStream output = new FileOutputStream(outputFile)) {
            properties.store(output, "Configuration File");
            System.out.println("✓ 配置已保存到: " + outputFile);
        }
    }
    
    /**
     * 设置配置项
     */
    public void setProperty(String key, String value) {
        properties.setProperty(key, value);
    }
}
