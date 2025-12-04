package httpserver26;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * HTTP服务器演示程序
 */
public class HttpServerDemo {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     简单HTTP服务器演示程序");
        System.out.println("========================================\n");
        
        // 创建Web根目录
        String webRoot = "webroot";
        File webRootDir = new File(webRoot);
        if (!webRootDir.exists()) {
            webRootDir.mkdirs();
            System.out.println("创建Web根目录: " + webRoot);
        }
        
        // 创建示例HTML文件
        createSampleFiles(webRoot);
        
        // 设置端口
        int port = 8080;
        
        System.out.println("\n服务器配置:");
        System.out.println("- 端口: " + port);
        System.out.println("- Web根目录: " + webRoot);
        System.out.println("\n可访问的URL:");
        System.out.println("- http://localhost:" + port + "/ (首页)");
        System.out.println("- http://localhost:" + port + "/hello (问候页面)");
        System.out.println("- http://localhost:" + port + "/time (服务器时间)");
        System.out.println("- http://localhost:" + port + "/stats (访问统计)");
        System.out.println("- http://localhost:" + port + "/about.html (关于页面)");
        System.out.println("- http://localhost:" + port + "/contact.html (联系页面)");
        System.out.println("\n提示: 在浏览器中打开上述URL进行测试");
        System.out.println("提示: 按 Ctrl+C 停止服务器\n");
        
        // 创建并启动服务器
        SimpleHttpServer server = new SimpleHttpServer(port, webRoot);
        
        // 添加关闭钩子
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\n正在关闭服务器...");
            server.stop();
        }));
        
        // 启动服务器（阻塞）
        server.start();
    }
    
    /**
     * 创建示例HTML文件
     */
    private static void createSampleFiles(String webRoot) {
        try {
            // 创建首页
            createIndexPage(webRoot);
            
            // 创建关于页面
            createAboutPage(webRoot);
            
            // 创建联系页面
            createContactPage(webRoot);
            
            System.out.println("示例HTML文件创建成功");
            
        } catch (IOException e) {
            System.err.println("创建示例文件时出错: " + e.getMessage());
        }
    }
    
    /**
     * 创建首页
     */
    private static void createIndexPage(String webRoot) throws IOException {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang='zh-CN'>\n");
        html.append("<head>\n");
        html.append("    <meta charset='UTF-8'>\n");
        html.append("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>\n");
        html.append("    <title>简单HTTP服务器 - 首页</title>\n");
        html.append("    <style>\n");
        html.append("        * { margin: 0; padding: 0; box-sizing: border-box; }\n");
        html.append("        body {\n");
        html.append("            font-family: 'Segoe UI', Arial, sans-serif;\n");
        html.append("            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);\n");
        html.append("            min-height: 100vh;\n");
        html.append("            display: flex;\n");
        html.append("            justify-content: center;\n");
        html.append("            align-items: center;\n");
        html.append("            padding: 20px;\n");
        html.append("        }\n");
        html.append("        .container {\n");
        html.append("            background: white;\n");
        html.append("            border-radius: 20px;\n");
        html.append("            box-shadow: 0 20px 60px rgba(0,0,0,0.3);\n");
        html.append("            padding: 50px;\n");
        html.append("            max-width: 800px;\n");
        html.append("            width: 100%;\n");
        html.append("        }\n");
        html.append("        h1 {\n");
        html.append("            color: #667eea;\n");
        html.append("            text-align: center;\n");
        html.append("            margin-bottom: 30px;\n");
        html.append("            font-size: 2.5em;\n");
        html.append("        }\n");
        html.append("        .welcome {\n");
        html.append("            text-align: center;\n");
        html.append("            font-size: 1.2em;\n");
        html.append("            color: #555;\n");
        html.append("            margin-bottom: 40px;\n");
        html.append("        }\n");
        html.append("        .links {\n");
        html.append("            display: grid;\n");
        html.append("            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));\n");
        html.append("            gap: 20px;\n");
        html.append("            margin-top: 30px;\n");
        html.append("        }\n");
        html.append("        .link-card {\n");
        html.append("            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);\n");
        html.append("            color: white;\n");
        html.append("            padding: 30px 20px;\n");
        html.append("            border-radius: 15px;\n");
        html.append("            text-align: center;\n");
        html.append("            text-decoration: none;\n");
        html.append("            transition: transform 0.3s, box-shadow 0.3s;\n");
        html.append("            display: block;\n");
        html.append("        }\n");
        html.append("        .link-card:hover {\n");
        html.append("            transform: translateY(-5px);\n");
        html.append("            box-shadow: 0 10px 30px rgba(0,0,0,0.3);\n");
        html.append("        }\n");
        html.append("        .link-card .icon {\n");
        html.append("            font-size: 2em;\n");
        html.append("            margin-bottom: 10px;\n");
        html.append("        }\n");
        html.append("        .link-card .title {\n");
        html.append("            font-size: 1.2em;\n");
        html.append("            font-weight: bold;\n");
        html.append("        }\n");
        html.append("        .features {\n");
        html.append("            margin-top: 40px;\n");
        html.append("            padding: 20px;\n");
        html.append("            background: #f8f9fa;\n");
        html.append("            border-radius: 10px;\n");
        html.append("        }\n");
        html.append("        .features h2 {\n");
        html.append("            color: #667eea;\n");
        html.append("            margin-bottom: 15px;\n");
        html.append("        }\n");
        html.append("        .features ul {\n");
        html.append("            list-style: none;\n");
        html.append("            padding-left: 0;\n");
        html.append("        }\n");
        html.append("        .features li {\n");
        html.append("            padding: 10px 0;\n");
        html.append("            color: #555;\n");
        html.append("        }\n");
        html.append("        .features li:before {\n");
        html.append("            content: '✓ ';\n");
        html.append("            color: #4CAF50;\n");
        html.append("            font-weight: bold;\n");
        html.append("            margin-right: 10px;\n");
        html.append("        }\n");
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <div class='container'>\n");
        html.append("        <h1>🚀 简单HTTP服务器</h1>\n");
        html.append("        <div class='welcome'>\n");
        html.append("            <p>欢迎使用Java编写的简单HTTP服务器！</p>\n");
        html.append("            <p>这是一个支持GET请求的轻量级Web服务器</p>\n");
        html.append("        </div>\n");
        html.append("        \n");
        html.append("        <div class='links'>\n");
        html.append("            <a href='/hello' class='link-card'>\n");
        html.append("                <div class='icon'>👋</div>\n");
        html.append("                <div class='title'>问候页面</div>\n");
        html.append("            </a>\n");
        html.append("            <a href='/time' class='link-card'>\n");
        html.append("                <div class='icon'>🕐</div>\n");
        html.append("                <div class='title'>服务器时间</div>\n");
        html.append("            </a>\n");
        html.append("            <a href='/stats' class='link-card'>\n");
        html.append("                <div class='icon'>📊</div>\n");
        html.append("                <div class='title'>访问统计</div>\n");
        html.append("            </a>\n");
        html.append("            <a href='/about.html' class='link-card'>\n");
        html.append("                <div class='icon'>ℹ️</div>\n");
        html.append("                <div class='title'>关于</div>\n");
        html.append("            </a>\n");
        html.append("            <a href='/contact.html' class='link-card'>\n");
        html.append("                <div class='icon'>📧</div>\n");
        html.append("                <div class='title'>联系</div>\n");
        html.append("            </a>\n");
        html.append("        </div>\n");
        html.append("        \n");
        html.append("        <div class='features'>\n");
        html.append("            <h2>服务器特性</h2>\n");
        html.append("            <ul>\n");
        html.append("                <li>支持HTTP GET请求</li>\n");
        html.append("                <li>多线程处理客户端连接</li>\n");
        html.append("                <li>自动识别文件类型（MIME类型）</li>\n");
        html.append("                <li>访问统计功能</li>\n");
        html.append("                <li>404错误页面</li>\n");
        html.append("                <li>动态内容生成</li>\n");
        html.append("            </ul>\n");
        html.append("        </div>\n");
        html.append("    </div>\n");
        html.append("</body>\n");
        html.append("</html>");
        
        FileWriter writer = new FileWriter(webRoot + "/index.html");
        writer.write(html.toString());
        writer.close();
    }
    
    /**
     * 创建关于页面
     */
    private static void createAboutPage(String webRoot) throws IOException {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang='zh-CN'>\n");
        html.append("<head>\n");
        html.append("    <meta charset='UTF-8'>\n");
        html.append("    <title>关于 - 简单HTTP服务器</title>\n");
        html.append("    <style>\n");
        html.append("        body { font-family: Arial; margin: 40px; background: #f5f5f5; }\n");
        html.append("        .container { background: white; padding: 40px; border-radius: 10px; max-width: 800px; margin: 0 auto; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }\n");
        html.append("        h1 { color: #667eea; }\n");
        html.append("        .info { line-height: 1.8; color: #555; }\n");
        html.append("        .back { display: inline-block; margin-top: 20px; padding: 10px 20px; background: #667eea; color: white; text-decoration: none; border-radius: 5px; }\n");
        html.append("        .back:hover { background: #764ba2; }\n");
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <div class='container'>\n");
        html.append("        <h1>ℹ️ 关于本服务器</h1>\n");
        html.append("        <div class='info'>\n");
        html.append("            <h2>项目介绍</h2>\n");
        html.append("            <p>这是一个使用Java编写的简单HTTP服务器，用于演示基本的Web服务器功能。</p>\n");
        html.append("            \n");
        html.append("            <h2>技术栈</h2>\n");
        html.append("            <ul>\n");
        html.append("                <li>Java Socket编程</li>\n");
        html.append("                <li>多线程处理</li>\n");
        html.append("                <li>HTTP协议</li>\n");
        html.append("                <li>文件I/O操作</li>\n");
        html.append("            </ul>\n");
        html.append("            \n");
        html.append("            <h2>功能特性</h2>\n");
        html.append("            <ul>\n");
        html.append("                <li>处理HTTP GET请求</li>\n");
        html.append("                <li>返回静态HTML文件</li>\n");
        html.append("                <li>动态生成页面内容</li>\n");
        html.append("                <li>请求统计功能</li>\n");
        html.append("                <li>自定义404页面</li>\n");
        html.append("            </ul>\n");
        html.append("            \n");
        html.append("            <h2>版本信息</h2>\n");
        html.append("            <p>版本: 1.0.0</p>\n");
        html.append("            <p>开发语言: Java</p>\n");
        html.append("            <p>开发时间: 2025年</p>\n");
        html.append("        </div>\n");
        html.append("        <a href='/' class='back'>← 返回首页</a>\n");
        html.append("    </div>\n");
        html.append("</body>\n");
        html.append("</html>");
        
        FileWriter writer = new FileWriter(webRoot + "/about.html");
        writer.write(html.toString());
        writer.close();
    }
    
    /**
     * 创建联系页面
     */
    private static void createContactPage(String webRoot) throws IOException {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang='zh-CN'>\n");
        html.append("<head>\n");
        html.append("    <meta charset='UTF-8'>\n");
        html.append("    <title>联系我们 - 简单HTTP服务器</title>\n");
        html.append("    <style>\n");
        html.append("        body { font-family: Arial; margin: 40px; background: #f5f5f5; }\n");
        html.append("        .container { background: white; padding: 40px; border-radius: 10px; max-width: 800px; margin: 0 auto; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }\n");
        html.append("        h1 { color: #667eea; }\n");
        html.append("        .contact-info { line-height: 2; color: #555; }\n");
        html.append("        .contact-item { padding: 15px; margin: 10px 0; background: #f8f9fa; border-radius: 5px; }\n");
        html.append("        .back { display: inline-block; margin-top: 20px; padding: 10px 20px; background: #667eea; color: white; text-decoration: none; border-radius: 5px; }\n");
        html.append("        .back:hover { background: #764ba2; }\n");
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <div class='container'>\n");
        html.append("        <h1>📧 联系我们</h1>\n");
        html.append("        <div class='contact-info'>\n");
        html.append("            <div class='contact-item'>\n");
        html.append("                <strong>📮 邮箱:</strong> example@example.com\n");
        html.append("            </div>\n");
        html.append("            <div class='contact-item'>\n");
        html.append("                <strong>🌐 网站:</strong> http://localhost:8080\n");
        html.append("            </div>\n");
        html.append("            <div class='contact-item'>\n");
        html.append("                <strong>💻 GitHub:</strong> github.com/example\n");
        html.append("            </div>\n");
        html.append("            <div class='contact-item'>\n");
        html.append("                <strong>📱 技术支持:</strong> 周一至周五 9:00-18:00\n");
        html.append("            </div>\n");
        html.append("        </div>\n");
        html.append("        <p style='margin-top: 30px; color: #888;'>感谢您使用简单HTTP服务器！</p>\n");
        html.append("        <a href='/' class='back'>← 返回首页</a>\n");
        html.append("    </div>\n");
        html.append("</body>\n");
        html.append("</html>");
        
        FileWriter writer = new FileWriter(webRoot + "/contact.html");
        writer.write(html.toString());
        writer.close();
    }
}
