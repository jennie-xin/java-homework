package tcpsocket21;

import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * TCP客户端
 * 连接服务器并发送消息
 */
public class TCPClient {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 8888;
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     TCP客户端");
        System.out.println("========================================");
        System.out.println("连接服务器: " + SERVER_HOST + ":" + SERVER_PORT);
        
        try (
            Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
            Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("✓ 连接成功！\n");
            System.out.println("========================================");
            System.out.println("可以开始发送消息了");
            System.out.println("输入 'bye' 退出");
            System.out.println("========================================\n");
            
            int messageCount = 0;
            
            while (true) {
                // 获取用户输入
                System.out.print("请输入消息: ");
                String message = scanner.nextLine();
                
                if (message.isEmpty()) {
                    continue;
                }
                
                messageCount++;
                
                // 发送消息到服务器
                out.println(message);
                System.out.println("✓ 消息已发送");
                
                // 接收服务器回复
                String reply = in.readLine();
                System.out.println("服务器回复: " + reply);
                System.out.println();
                
                // 如果发送"bye"，退出
                if (message.equalsIgnoreCase("bye")) {
                    System.out.println("========================================");
                    System.out.println("总共发送 " + messageCount + " 条消息");
                    System.out.println("断开连接");
                    System.out.println("========================================");
                    break;
                }
            }
            
        } catch (UnknownHostException e) {
            System.err.println("无法找到服务器: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("连接错误: " + e.getMessage());
            System.err.println("\n提示: 请确保服务器已启动");
        }
    }
}
