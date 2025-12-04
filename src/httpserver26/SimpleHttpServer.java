package httpserver26;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 简单的HTTP服务器
 * 支持处理GET请求并返回响应
 */
public class SimpleHttpServer {
    private int port;
    private String webRoot;
    private boolean running;
    private Map<String, Integer> requestStats;
    
    public SimpleHttpServer(int port, String webRoot) {
        this.port = port;
        this.webRoot = webRoot;
        this.running = false;
        this.requestStats = new HashMap<>();
    }
    
    /**
     * 启动服务器
     */
    public void start() {
        running = true;
        
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("========================================");
            System.out.println("简单HTTP服务器已启动");
            System.out.println("监听端口: " + port);
            System.out.println("Web根目录: " + webRoot);
            System.out.println("访问地址: http://localhost:" + port);
            System.out.println("========================================\n");
            
            while (running) {
                try {
                    Socket clientSocket = serverSocket.accept();
                    // 为每个客户端请求创建新线程处理
                    new Thread(new ClientHandler(clientSocket)).start();
                } catch (IOException e) {
                    if (running) {
                        System.err.println("接受客户端连接时出错: " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("无法启动服务器: " + e.getMessage());
        }
    }
    
    /**
     * 停止服务器
     */
    public void stop() {
        running = false;
        System.out.println("\n服务器已停止");
    }
    
    /**
     * 客户端请求处理器
     */
    private class ClientHandler implements Runnable {
        private Socket clientSocket;
        
        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
        }
        
        @Override
        public void run() {
            try (
                BufferedReader in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));
                OutputStream out = clientSocket.getOutputStream()
            ) {
                // 读取HTTP请求
                String requestLine = in.readLine();
                if (requestLine == null || requestLine.isEmpty()) {
                    return;
                }
                
                System.out.println("[" + getCurrentTime() + "] " + requestLine);
                
                // 读取请求头
                Map<String, String> headers = new HashMap<>();
                String line;
                while ((line = in.readLine()) != null && !line.isEmpty()) {
                    int colonIndex = line.indexOf(':');
                    if (colonIndex > 0) {
                        String key = line.substring(0, colonIndex).trim();
                        String value = line.substring(colonIndex + 1).trim();
                        headers.put(key, value);
                    }
                }
                
                // 解析请求行
                String[] requestParts = requestLine.split(" ");
                if (requestParts.length < 3) {
                    sendResponse(out, 400, "text/plain", "Bad Request".getBytes());
                    return;
                }
                
                String method = requestParts[0];
                String path = requestParts[1];
                
                // 统计请求
                requestStats.put(path, requestStats.getOrDefault(path, 0) + 1);
                
                // 只处理GET请求
                if (!method.equals("GET")) {
                    sendResponse(out, 405, "text/plain", 
                        "Method Not Allowed. Only GET is supported.".getBytes());
                    return;
                }
                
                // 处理请求路径
                handleGetRequest(out, path);
                
            } catch (IOException e) {
                System.err.println("处理客户端请求时出错: " + e.getMessage());
            } finally {
                try {
                    clientSocket.close();
                } catch (IOException e) {
                    // 忽略关闭异常
                }
            }
        }
        
        /**
         * 处理GET请求
         */
        private void handleGetRequest(OutputStream out, String path) throws IOException {
            // 处理根路径
            if (path.equals("/")) {
                path = "/index.html";
            }
            
            // 特殊路径处理
            if (path.equals("/stats")) {
                sendStatsPage(out);
                return;
            }
            
            if (path.equals("/time")) {
                sendTimePage(out);
                return;
            }
            
            if (path.equals("/hello")) {
                sendHelloPage(out);
                return;
            }
            
            // 尝试读取文件
            Path filePath = Paths.get(webRoot + path);
            
            if (Files.exists(filePath) && !Files.isDirectory(filePath)) {
                // 文件存在，读取并返回
                byte[] content = Files.readAllBytes(filePath);
                String contentType = getContentType(path);
                sendResponse(out, 200, contentType, content);
            } else {
                // 文件不存在，返回404
                send404Page(out, path);
            }
        }
        
        /**
         * 发送HTTP响应
         */
        private void sendResponse(OutputStream out, int statusCode, 
                                 String contentType, byte[] content) throws IOException {
            String statusText = getStatusText(statusCode);
            
            // 构建响应头
            StringBuilder response = new StringBuilder();
            response.append("HTTP/1.1 ").append(statusCode).append(" ").append(statusText).append("\r\n");
            response.append("Server: SimpleHttpServer/1.0\r\n");
            response.append("Date: ").append(getCurrentTime()).append("\r\n");
            response.append("Content-Type: ").append(contentType).append("; charset=UTF-8\r\n");
            response.append("Content-Length: ").append(content.length).append("\r\n");
            response.append("Connection: close\r\n");
            response.append("\r\n");
            
            // 发送响应头和内容
            out.write(response.toString().getBytes());
            out.write(content);
            out.flush();
        }
        
        /**
         * 发送统计页面
         */
        private void sendStatsPage(OutputStream out) throws IOException {
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
            html.append("<title>服务器统计</title>");
            html.append("<style>body{font-family:Arial;margin:40px;}");
            html.append("table{border-collapse:collapse;width:100%;}");
            html.append("th,td{border:1px solid #ddd;padding:12px;text-align:left;}");
            html.append("th{background-color:#4CAF50;color:white;}</style>");
            html.append("</head><body>");
            html.append("<h1>📊 服务器统计信息</h1>");
            html.append("<p>当前时间: ").append(getCurrentTime()).append("</p>");
            html.append("<h2>请求统计</h2>");
            html.append("<table><tr><th>路径</th><th>访问次数</th></tr>");
            
            for (Map.Entry<String, Integer> entry : requestStats.entrySet()) {
                html.append("<tr><td>").append(entry.getKey()).append("</td>");
                html.append("<td>").append(entry.getValue()).append("</td></tr>");
            }
            
            html.append("</table>");
            html.append("<br><a href='/'>返回首页</a>");
            html.append("</body></html>");
            
            sendResponse(out, 200, "text/html", html.toString().getBytes("UTF-8"));
        }
        
        /**
         * 发送时间页面
         */
        private void sendTimePage(OutputStream out) throws IOException {
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
            html.append("<title>服务器时间</title>");
            html.append("<style>body{font-family:Arial;margin:40px;text-align:center;}");
            html.append(".time{font-size:48px;color:#4CAF50;margin:50px;}</style>");
            html.append("</head><body>");
            html.append("<h1>🕐 服务器时间</h1>");
            html.append("<div class='time'>").append(getCurrentTime()).append("</div>");
            html.append("<a href='/'>返回首页</a>");
            html.append("</body></html>");
            
            sendResponse(out, 200, "text/html", html.toString().getBytes("UTF-8"));
        }
        
        /**
         * 发送Hello页面
         */
        private void sendHelloPage(OutputStream out) throws IOException {
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
            html.append("<title>Hello</title>");
            html.append("<style>body{font-family:Arial;margin:40px;text-align:center;}");
            html.append(".greeting{font-size:36px;color:#2196F3;margin:50px;}</style>");
            html.append("</head><body>");
            html.append("<h1>👋 欢迎访问</h1>");
            html.append("<div class='greeting'>Hello from Simple HTTP Server!</div>");
            html.append("<p>这是一个用Java编写的简单HTTP服务器</p>");
            html.append("<a href='/'>返回首页</a>");
            html.append("</body></html>");
            
            sendResponse(out, 200, "text/html", html.toString().getBytes("UTF-8"));
        }
        
        /**
         * 发送404页面
         */
        private void send404Page(OutputStream out, String path) throws IOException {
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
            html.append("<title>404 Not Found</title>");
            html.append("<style>body{font-family:Arial;margin:40px;text-align:center;}");
            html.append(".error{font-size:72px;color:#f44336;}</style>");
            html.append("</head><body>");
            html.append("<div class='error'>404</div>");
            html.append("<h1>页面未找到</h1>");
            html.append("<p>请求的路径不存在: ").append(path).append("</p>");
            html.append("<a href='/'>返回首页</a>");
            html.append("</body></html>");
            
            sendResponse(out, 404, "text/html", html.toString().getBytes("UTF-8"));
        }
        
        /**
         * 获取内容类型
         */
        private String getContentType(String path) {
            if (path.endsWith(".html") || path.endsWith(".htm")) {
                return "text/html";
            } else if (path.endsWith(".css")) {
                return "text/css";
            } else if (path.endsWith(".js")) {
                return "application/javascript";
            } else if (path.endsWith(".json")) {
                return "application/json";
            } else if (path.endsWith(".jpg") || path.endsWith(".jpeg")) {
                return "image/jpeg";
            } else if (path.endsWith(".png")) {
                return "image/png";
            } else if (path.endsWith(".gif")) {
                return "image/gif";
            } else if (path.endsWith(".txt")) {
                return "text/plain";
            } else {
                return "application/octet-stream";
            }
        }
        
        /**
         * 获取状态码文本
         */
        private String getStatusText(int statusCode) {
            switch (statusCode) {
                case 200: return "OK";
                case 400: return "Bad Request";
                case 404: return "Not Found";
                case 405: return "Method Not Allowed";
                case 500: return "Internal Server Error";
                default: return "Unknown";
            }
        }
        
        /**
         * 获取当前时间
         */
        private String getCurrentTime() {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return sdf.format(new Date());
        }
    }
}
