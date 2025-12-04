package tcpsocket21;

import java.io.*;
import java.net.*;

/**
 * TCP服务器
 * 监听客户端连接并接收消息
 */
public class TCPServer {
    private static final int PORT = 8888;
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     TCP服务器");
        System.out.println("========================================");
        System.out.println("服务器启动中...");
        System.out.println("监听端口: " + PORT);
        System.out.println("等待客户端连接...\n");
        
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            
            while (true) {
                // 等待客户端连接
                Socket clientSocket = serverSocket.accept();
                
                // 获取客户端信息
                String clientAddress = clientSocket.getInetAddress().getHostAddress();
                int clientPort = clientSocket.getPort();
                
                System.out.println("========================================");
                System.out.println("客户端已连接！");
                System.out.println("客户端地址: " + clientAddress);
                System.out.println("客户端端口: " + clientPort);
                System.out.println("========================================\n");
                
                // 处理客户端消息
                handleClient(clientSocket);
                
                // 关闭连接
                clientSocket.close();
                System.out.println("\n客户端断开连接\n");
                System.out.println("等待下一个客户端连接...\n");
            }
            
        } catch (IOException e) {
            System.err.println("服务器错误: " + e.getMessage());
        }
    }
    
    /**
     * 处理客户端消息
     */
    private static void handleClient(Socket clientSocket) {
        try (
            BufferedReader in = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(
                clientSocket.getOutputStream(), true)
        ) {
            String message;
            int messageCount = 0;
            
            // 接收客户端消息
            while ((message = in.readLine()) != null) {
                messageCount++;
                System.out.println("收到消息 #" + messageCount + ": " + message);
                
                // 发送回复
                String reply = "服务器已收到: " + message;
                out.println(reply);
                System.out.println("发送回复: " + reply);
                
                // 如果收到"bye"，结束通信
                if (message.equalsIgnoreCase("bye")) {
                    System.out.println("\n客户端请求断开连接");
                    break;
                }
            }
            
            System.out.println("\n总共接收 " + messageCount + " 条消息");
            
        } catch (IOException e) {
            System.err.println("处理客户端消息时出错: " + e.getMessage());
        }
    }
}
