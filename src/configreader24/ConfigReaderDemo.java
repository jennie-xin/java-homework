package configreader24;

import java.io.IOException;

/**
 * 配置文件读取演示程序
 */
public class ConfigReaderDemo {
    public static void main(String[] args) {

        System.out.println("     配置文件读取演示");

        
        // 创建示例配置文件
        createSampleConfig();
        
        // 读取配置文件
        String configFile = "config.properties";
        ConfigReader reader = new ConfigReader(configFile);
        
        try {
            // 加载配置
            reader.loadConfig();
            
            // 显示所有配置
            reader.displayAll();
            
            // 读取各种类型的配置
            System.out.println("========== 读取配置项 ==========");
            
            // 字符串配置
            String appName = reader.getString("app.name");
            System.out.println("应用名称: " + appName);
            
            String version = reader.getString("app.version");
            System.out.println("应用版本: " + version);
            
            String author = reader.getString("app.author", "未知作者");
            System.out.println("应用作者: " + author);
            
            // 整数配置
            int port = reader.getInt("server.port");
            System.out.println("服务器端口: " + port);
            
            int maxConnections = reader.getInt("server.max_connections");
            System.out.println("最大连接数: " + maxConnections);
            
            int timeout = reader.getInt("server.timeout", 30);
            System.out.println("超时时间: " + timeout + "秒");
            
            // 布尔配置
            boolean debugMode = reader.getBoolean("debug.enabled");
            System.out.println("调试模式: " + (debugMode ? "开启" : "关闭"));
            
            boolean logging = reader.getBoolean("logging.enabled");
            System.out.println("日志记录: " + (logging ? "开启" : "关闭"));
            
            // 数据库配置
            System.out.println("\n========== 数据库配置 ==========");
            String dbHost = reader.getString("database.host");
            int dbPort = reader.getInt("database.port");
            String dbName = reader.getString("database.name");
            String dbUser = reader.getString("database.user");
            
            System.out.println("数据库主机: " + dbHost);
            System.out.println("数据库端口: " + dbPort);
            System.out.println("数据库名称: " + dbName);
            System.out.println("数据库用户: " + dbUser);
            
            // 修改配置并保存
            System.out.println("\n========== 修改配置 ==========");
            reader.setProperty("app.version", "2.0.0");
            reader.setProperty("server.port", "9090");
            reader.setProperty("debug.enabled", "false");
            
            System.out.println("修改了以下配置:");
            System.out.println("- app.version: 1.0.0 -> 2.0.0");
            System.out.println("- server.port: 8080 -> 9090");
            System.out.println("- debug.enabled: true -> false");
            
            // 保存到新文件
            String newConfigFile = "config_new.properties";
            reader.saveConfig(newConfigFile);
            
            // 验证新配置
            System.out.println("\n========== 验证新配置 ==========");
            ConfigReader newReader = new ConfigReader(newConfigFile);
            newReader.loadConfig();
            
            System.out.println("新版本: " + newReader.getString("app.version"));
            System.out.println("新端口: " + newReader.getInt("server.port"));
            System.out.println("调试模式: " + (newReader.getBoolean("debug.enabled") ? "开启" : "关闭"));
            
            System.out.println("\n========================================");
            System.out.println("     演示完成！");
            System.out.println("========================================");
            
        } catch (IOException e) {
            System.err.println("读取配置文件时出错: " + e.getMessage());
        }
    }
    
    /**
     * 创建示例配置文件
     */
    private static void createSampleConfig() {
        ConfigReader writer = new ConfigReader("config.properties");
        
        // 应用配置
        writer.setProperty("app.name", "配置文件读取演示");
        writer.setProperty("app.version", "1.0.0");
        writer.setProperty("app.author", "Java开发者");
        
        // 服务器配置
        writer.setProperty("server.port", "8080");
        writer.setProperty("server.max_connections", "100");
        writer.setProperty("server.timeout", "30");
        
        // 调试配置
        writer.setProperty("debug.enabled", "true");
        writer.setProperty("logging.enabled", "true");
        writer.setProperty("logging.level", "INFO");
        
        // 数据库配置
        writer.setProperty("database.host", "localhost");
        writer.setProperty("database.port", "3306");
        writer.setProperty("database.name", "mydb");
        writer.setProperty("database.user", "root");
        
        try {
            writer.saveConfig("config.properties");
            System.out.println("✓ 示例配置文件创建成功\n");
        } catch (IOException e) {
            System.err.println("创建配置文件时出错: " + e.getMessage());
        }
    }
}
